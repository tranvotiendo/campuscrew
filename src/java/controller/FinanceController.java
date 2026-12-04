package controller;

import dao.ClubDAO;
import dao.FinanceDAO;
import dto.ClubDTO;
import dto.FinanceDTO;
import dto.UserDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author tranvotiendo
 */
@WebServlet(name = "FinanceController", urlPatterns = {"/FinanceController"})
public class FinanceController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        UserDTO user = (UserDTO) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        FinanceDAO financeDAO = new FinanceDAO();
        ClubDAO clubDAO = new ClubDAO();
        Integer scopeClubID = "PRESIDENT".equals(user.getRoleID()) ? user.getClubID() : null;

        if ("AddFinance".equals(action)) {
            String title = request.getParameter("title");
            String category = request.getParameter("category");
            String txType = request.getParameter("txType");
            String txDate = request.getParameter("txDate");
            if (txDate == null || txDate.trim().isEmpty()) {
                txDate = "2025-06-15";
            }
            int clubID = scopeClubID != null ? scopeClubID : 1;
            if (scopeClubID == null) {
                try {
                    clubID = Integer.parseInt(request.getParameter("clubID"));
                } catch (NumberFormatException e) {
                }
            }
            long amount = 0;
            try {
                amount = Long.parseLong(request.getParameter("amount"));
            } catch (NumberFormatException e) {
            }
            if (title != null && !title.trim().isEmpty()) {
                FinanceDTO f = new FinanceDTO(0, clubID, "", title.trim(), category, amount, txType, txDate, "Chờ duyệt");
                financeDAO.addFinance(f);
                session.setAttribute("toastMessage", "Đã ghi nhận giao dịch tài chính");
            }
            response.sendRedirect("MainController?action=Finance");
            return;
        } else if ("DeleteFinance".equals(action)) {
            try {
                int financeID = Integer.parseInt(request.getParameter("financeID"));
                financeDAO.deleteFinance(financeID);
                session.setAttribute("toastMessage", "Đã xóa giao dịch");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Finance");
            return;
        }

        String txType = request.getParameter("txType");
        Integer filterClubID = scopeClubID;
        String selectedClubID = request.getParameter("clubID");
        if (scopeClubID == null && selectedClubID != null && !selectedClubID.trim().isEmpty()) {
            try {
                filterClubID = Integer.parseInt(selectedClubID);
            } catch (NumberFormatException e) {
            }
        }
        List<FinanceDTO> financeList = financeDAO.getAllFinance(txType, filterClubID);
        List<ClubDTO> clubs = clubDAO.getAllClubs(null);

        long totalThu = 0;
        long totalChi = 0;
        for (FinanceDTO f : financeList) {
            if ("THU".equals(f.getTxType())) {
                totalThu += f.getAmount();
            } else {
                totalChi += f.getAmount();
            }
        }

        request.setAttribute("financeList", financeList);
        request.setAttribute("clubs", clubs);
        request.setAttribute("txType", txType);
        request.setAttribute("selectedClubID", selectedClubID);
        request.setAttribute("totalThu", totalThu);
        request.setAttribute("totalChi", totalChi);
        request.setAttribute("balance", totalThu - totalChi);
        request.setAttribute("activeNav", "Finance");
        request.getRequestDispatcher("finance.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
