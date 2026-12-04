package controller;

import dao.ApprovalDAO;
import dto.ApprovalDTO;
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
@WebServlet(name = "ApprovalController", urlPatterns = {"/ApprovalController"})
public class ApprovalController extends HttpServlet {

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
        ApprovalDAO approvalDAO = new ApprovalDAO();

        if ("HandleApproval".equals(action)) {
            String status = request.getParameter("status");
            try {
                int approvalID = Integer.parseInt(request.getParameter("approvalID"));
                if (status != null && !status.trim().isEmpty()) {
                    approvalDAO.updateApprovalStatus(approvalID, status);
                    session.setAttribute("toastMessage", "Đã cập nhật trạng thái: " + status);
                }
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Approvals");
            return;
        }

        List<ApprovalDTO> approvals = approvalDAO.getAllApprovals();
        request.setAttribute("approvals", approvals);
        request.setAttribute("activeNav", "Approvals");
        request.getRequestDispatcher("approvals.jsp").forward(request, response);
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
