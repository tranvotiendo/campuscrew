package controller;

import dao.ClubDAO;
import dto.ClubDTO;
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
@WebServlet(name = "ClubController", urlPatterns = {"/ClubController"})
public class ClubController extends HttpServlet {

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
        ClubDAO clubDAO = new ClubDAO();
        boolean isCTSV = "CTSV".equals(user.getRoleID());

        if ("AddClub".equals(action) && isCTSV) {
            String clubName = request.getParameter("clubName");
            String clubType = request.getParameter("clubType");
            String color = request.getParameter("color");
            int membersCount = 0;
            try {
                membersCount = Integer.parseInt(request.getParameter("membersCount"));
            } catch (NumberFormatException e) {
                membersCount = 0;
            }
            if (clubName != null && !clubName.trim().isEmpty()) {
                ClubDTO club = new ClubDTO(0, clubName.trim(), clubType, 0, membersCount, 85, color != null ? color : "#ff765d", "Hoạt động");
                clubDAO.addClub(club);
                session.setAttribute("toastMessage", "Đã thêm câu lạc bộ " + clubName);
            }
            response.sendRedirect("MainController?action=Clubs");
            return;
        } else if ("SetClubStatus".equals(action) && isCTSV) {
            String status = request.getParameter("status");
            try {
                int clubID = Integer.parseInt(request.getParameter("clubID"));
                if (status != null && !status.trim().isEmpty()) {
                    clubDAO.updateClubStatus(clubID, status);
                    session.setAttribute("toastMessage", "Đã cập nhật trạng thái CLB thành: " + status);
                }
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Clubs");
            return;
        }

        String keyword = request.getParameter("keyword");
        List<ClubDTO> clubs = clubDAO.getAllClubs(keyword);
        request.setAttribute("clubs", clubs);
        request.setAttribute("keyword", keyword);
        request.setAttribute("activeNav", "Clubs");
        request.getRequestDispatcher("clubs.jsp").forward(request, response);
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
