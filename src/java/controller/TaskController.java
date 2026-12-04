package controller;

import dao.TaskDAO;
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
@WebServlet(name = "TaskController", urlPatterns = {"/TaskController"})
public class TaskController extends HttpServlet {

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
        TaskDAO taskDAO = new TaskDAO();
        boolean isPresident = "PRESIDENT".equals(user.getRoleID());
        Integer scopeClubID = isPresident ? user.getClubID() : null;

        if ("AddTask".equals(action) && isPresident && user.getClubID() != null) {
            String title = request.getParameter("title");
            String ownerName = request.getParameter("ownerName");
            String dueDateLabel = request.getParameter("dueDateLabel");
            boolean isUrgent = "on".equals(request.getParameter("isUrgent")) || "Hôm nay".equalsIgnoreCase(dueDateLabel);
            if (title != null && !title.trim().isEmpty()) {
                TaskDTO task = new TaskDTO(0, user.getClubID(), title.trim(), ownerName, dueDateLabel, isUrgent, false);
                taskDAO.addTask(task);
                session.setAttribute("toastMessage", "Đã thêm nhiệm vụ mới");
            }
            response.sendRedirect("MainController?action=Tasks");
            return;
        } else if ("ToggleTask".equals(action) && isPresident) {
            try {
                int taskID = Integer.parseInt(request.getParameter("taskID"));
                taskDAO.toggleTask(taskID);
            } catch (NumberFormatException e) {
            }
            String from = request.getParameter("from");
            response.sendRedirect("dashboard".equals(from) ? "MainController?action=Dashboard" : "MainController?action=Tasks");
            return;
        } else if ("DeleteTask".equals(action) && isPresident) {
            try {
                int taskID = Integer.parseInt(request.getParameter("taskID"));
                taskDAO.deleteTask(taskID);
                session.setAttribute("toastMessage", "Đã xóa nhiệm vụ");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Tasks");
            return;
        }

        List<TaskDTO> tasks = taskDAO.getTasks(scopeClubID);
        int completedCount = 0;
        for (TaskDTO t : tasks) {
            if (t.isDone()) {
                completedCount++;
            }
        }
        request.setAttribute("tasks", tasks);
        request.setAttribute("completedCount", completedCount);
        request.setAttribute("activeNav", "Tasks");
        request.getRequestDispatcher("tasks.jsp").forward(request, response);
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
