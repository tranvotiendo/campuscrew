package controller;

import dao.ClubDAO;
import dao.ParticipantDAO;
import dao.ReportDAO;
import dto.ClubDTO;
import dto.ParticipantDTO;
import dto.ReportDTO;
import dto.UserDTO;
import java.io.IOException;
import java.io.PrintWriter;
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
@WebServlet(name = "ReportController", urlPatterns = {"/ReportController"})
public class ReportController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        UserDTO user = (UserDTO) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        String term = request.getParameter("term");
        if (term == null || term.trim().isEmpty()) {
            term = "Summer 2025";
        }

        ParticipantDAO participantDAO = new ParticipantDAO();

        // CTSV xuat diem phong trao sinh vien ra file CSV (mo bang Excel khong loi font UTF-8)
        if ("ExportPoints".equals(action)) {
            List<ParticipantDTO> studentPoints = participantDAO.getStudentMovementSummary(term);
            response.setContentType("text/csv; charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment; filename=\"DiemPhongTrao_" + term.replace(" ", "_") + ".csv\"");
            try (PrintWriter out = response.getWriter()) {
                out.write('\uFEFF'); // UTF-8 BOM cho Excel
                out.println("MSSV,Ho va Ten,So hoat dong tham gia,Tong diem phong trao,Hoc ky");
                for (ParticipantDTO sp : studentPoints) {
                    out.println(sp.getStudentCode() + ",\"" + sp.getFullName() + "\"," + sp.getActivityID() + "," + sp.getPointsAwarded() + "," + term);
                }
            }
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        ReportDAO reportDAO = new ReportDAO();
        ClubDAO clubDAO = new ClubDAO();

        List<ReportDTO> reports = reportDAO.getReportsByTerm(term);
        List<ClubDTO> top5Clubs = clubDAO.getTop5ActiveClubs();
        List<ParticipantDTO> studentPoints = participantDAO.getStudentMovementSummary(term);

        request.setAttribute("reports", reports);
        request.setAttribute("top5Clubs", top5Clubs);
        request.setAttribute("studentPoints", studentPoints);
        request.setAttribute("term", term);
        request.setAttribute("activeNav", "Reports");
        request.getRequestDispatcher("reports.jsp").forward(request, response);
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
