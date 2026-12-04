package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author tranvotiendo
 */
@WebServlet(name = "MainController", urlPatterns = {"/MainController"})
public class MainController extends HttpServlet {

    private static final String LOGIN_PAGE = "login.jsp";
    private static final String LOGIN_SERVLET = "LoginController";
    private static final String LOGOUT_SERVLET = "LogoutController";
    private static final String DASHBOARD_SERVLET = "DashboardController";
    private static final String CLUB_SERVLET = "ClubController";
    private static final String MEMBER_SERVLET = "MemberController";
    private static final String ACTIVITY_SERVLET = "ActivityController";
    private static final String TASK_SERVLET = "TaskController";
    private static final String FINANCE_SERVLET = "FinanceController";
    private static final String REPORT_SERVLET = "ReportController";
    private static final String APPROVAL_SERVLET = "ApprovalController";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }

        String url = LOGIN_PAGE;
        switch (action) {
            case "Login":
                url = LOGIN_SERVLET;
                break;
            case "Logout":
                url = LOGOUT_SERVLET;
                break;
            case "Dashboard":
                url = DASHBOARD_SERVLET;
                break;
            case "Clubs":
            case "AddClub":
            case "SetClubStatus":
                url = CLUB_SERVLET;
                break;
            case "Members":
            case "AddMember":
            case "DeleteMember":
                url = MEMBER_SERVLET;
                break;
            case "Activities":
            case "AddActivity":
            case "ApproveActivity":
            case "SubmitEvidence":
            case "RateActivity":
            case "DeleteActivity":
            case "Participants":
            case "AddParticipant":
            case "DeleteParticipant":
                url = ACTIVITY_SERVLET;
                break;
            case "Tasks":
            case "AddTask":
            case "ToggleTask":
            case "DeleteTask":
                url = TASK_SERVLET;
                break;
            case "Finance":
            case "AddFinance":
            case "DeleteFinance":
                url = FINANCE_SERVLET;
                break;
            case "Reports":
            case "ExportPoints":
                url = REPORT_SERVLET;
                break;
            case "Approvals":
            case "HandleApproval":
                url = APPROVAL_SERVLET;
                break;
            default:
                url = LOGIN_PAGE;
                break;
        }
        request.getRequestDispatcher(url).forward(request, response);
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
