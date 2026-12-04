package controller;

import dao.ClubDAO;
import dao.MemberDAO;
import dto.ClubDTO;
import dto.MemberDTO;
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
@WebServlet(name = "MemberController", urlPatterns = {"/MemberController"})
public class MemberController extends HttpServlet {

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
        MemberDAO memberDAO = new MemberDAO();
        ClubDAO clubDAO = new ClubDAO();
        boolean isPresident = "PRESIDENT".equals(user.getRoleID());
        Integer scopeClubID = isPresident ? user.getClubID() : null;

        // Chi Chu nhiem CLB (PRESIDENT) moi duoc them/xoa thanh vien cua CLB minh
        if ("AddMember".equals(action) && isPresident && user.getClubID() != null) {
            String studentCode = request.getParameter("studentCode");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String roleName = request.getParameter("roleName");
            String joinDate = request.getParameter("joinDate");
            String joinTerm = request.getParameter("joinTerm");
            if (joinDate == null || joinDate.trim().isEmpty()) {
                joinDate = "2025-06-15";
            }
            if (fullName != null && !fullName.trim().isEmpty()) {
                MemberDTO m = new MemberDTO(0, studentCode, fullName.trim(), email, user.getClubID(), "", roleName, joinDate, joinTerm, "Đang hoạt động");
                memberDAO.addMember(m);
                session.setAttribute("toastMessage", "Đã thêm thành viên " + fullName);
            }
            response.sendRedirect("MainController?action=Members");
            return;
        } else if ("DeleteMember".equals(action) && isPresident) {
            try {
                int memberID = Integer.parseInt(request.getParameter("memberID"));
                memberDAO.deleteMember(memberID);
                session.setAttribute("toastMessage", "Đã xóa thành viên khỏi CLB");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Members");
            return;
        }

        String keyword = request.getParameter("keyword");
        Integer filterClubID = scopeClubID;
        String selectedClubID = request.getParameter("clubID");
        if (!isPresident && selectedClubID != null && !selectedClubID.trim().isEmpty()) {
            try {
                filterClubID = Integer.parseInt(selectedClubID);
            } catch (NumberFormatException e) {
            }
        }
        List<MemberDTO> members = memberDAO.getMembers(keyword, filterClubID);
        List<ClubDTO> clubs = clubDAO.getAllClubs(null);
        request.setAttribute("members", members);
        request.setAttribute("clubs", clubs);
        request.setAttribute("keyword", keyword);
        request.setAttribute("selectedClubID", selectedClubID);
        request.setAttribute("activeNav", "Members");
        request.getRequestDispatcher("members.jsp").forward(request, response);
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
