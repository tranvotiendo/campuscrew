package controller;

import dao.ActivityDAO;
import dao.ApprovalDAO;
import dao.ClubDAO;
import dao.MemberDAO;
import dao.RoomDAO;
import dao.TaskDAO;
import dto.ActivityDTO;
import dto.ApprovalDTO;
import dto.ClubDTO;
import dto.MemberDTO;
import dto.RoomDTO;
import dto.TaskDTO;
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
@WebServlet(name = "DashboardController", urlPatterns = {"/DashboardController"})
public class DashboardController extends HttpServlet {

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

        String term = request.getParameter("term");
        if (term == null || term.trim().isEmpty()) {
            term = "Summer 2025";
        }

        Integer scopeClubID = "PRESIDENT".equals(user.getRoleID()) ? user.getClubID() : null;

        ClubDAO clubDAO = new ClubDAO();
        MemberDAO memberDAO = new MemberDAO();
        ActivityDAO activityDAO = new ActivityDAO();
        TaskDAO taskDAO = new TaskDAO();
        ApprovalDAO approvalDAO = new ApprovalDAO();
        RoomDAO roomDAO = new RoomDAO();

        List<ClubDTO> allClubs = clubDAO.getAllClubs(null);
        List<ClubDTO> top5Clubs = clubDAO.getTop5ActiveClubs();
        List<MemberDTO> members = memberDAO.getMembers(null, scopeClubID);
        List<ActivityDTO> activities = activityDAO.getActivities(null, term, scopeClubID);
        List<TaskDTO> tasks = taskDAO.getTasks(scopeClubID);
        List<ApprovalDTO> approvals = approvalDAO.getAllApprovals();
        List<RoomDTO> rooms = roomDAO.getAllRooms();

        int completedTasks = 0;
        for (TaskDTO t : tasks) {
            if (t.isDone()) {
                completedTasks++;
            }
        }
        int pendingApprovals = 0;
        for (ApprovalDTO a : approvals) {
            if ("Chờ duyệt".equals(a.getStatus())) {
                pendingApprovals++;
            }
        }

        int confirmedActivities = 0;
        for (ActivityDTO act : activities) {
            if ("Đã xác nhận".equals(act.getStatus())) {
                confirmedActivities++;
            }
        }
        int progressPercent = activities.isEmpty() ? 0 : (confirmedActivities * 100) / activities.size();

        request.setAttribute("term", term);
        request.setAttribute("clubs", top5Clubs);
        request.setAttribute("allClubs", allClubs);
        request.setAttribute("clubCount", allClubs.size());
        request.setAttribute("memberCount", members.size());
        request.setAttribute("activities", activities);
        request.setAttribute("activityCount", activities.size());
        request.setAttribute("confirmedActivities", confirmedActivities);
        request.setAttribute("progressPercent", progressPercent);
        request.setAttribute("tasks", tasks);
        request.setAttribute("completedTasks", completedTasks);
        request.setAttribute("approvals", approvals);
        request.setAttribute("pendingApprovals", pendingApprovals);
        request.setAttribute("rooms", rooms);
        request.setAttribute("activeNav", "Dashboard");

        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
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
