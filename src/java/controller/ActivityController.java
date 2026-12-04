package controller;

import dao.ActivityDAO;
import dao.ClubDAO;
import dao.ParticipantDAO;
import dao.RoomDAO;
import dto.ActivityDTO;
import dto.ClubDTO;
import dto.ParticipantDTO;
import dto.RoomDTO;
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
@WebServlet(name = "ActivityController", urlPatterns = {"/ActivityController"})
public class ActivityController extends HttpServlet {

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
        ActivityDAO activityDAO = new ActivityDAO();
        ClubDAO clubDAO = new ClubDAO();
        RoomDAO roomDAO = new RoomDAO();
        ParticipantDAO participantDAO = new ParticipantDAO();

        boolean isCTSV = "CTSV".equals(user.getRoleID());
        boolean isPresident = "PRESIDENT".equals(user.getRoleID());
        Integer scopeClubID = isPresident ? user.getClubID() : null;

        // CLB tao hoat dong moi va gui CTSV duyet
        if ("AddActivity".equals(action) && isPresident && user.getClubID() != null) {
            String title = request.getParameter("title");
            String eventDate = request.getParameter("eventDate");
            String timeRange = request.getParameter("timeRange");
            String location = request.getParameter("location");
            String term = request.getParameter("term");
            if (eventDate == null || eventDate.trim().isEmpty()) {
                eventDate = "2025-06-30";
            }
            if (timeRange == null || timeRange.trim().isEmpty()) {
                timeRange = "18:00 - 20:30";
            }
            if (location == null || location.trim().isEmpty()) {
                location = "Đề xuất phòng từ CTSV";
            }
            if (term == null || term.trim().isEmpty()) {
                term = "Summer 2025";
            }
            if (title != null && !title.trim().isEmpty()) {
                ActivityDTO act = new ActivityDTO(0, title.trim(), eventDate, "", "", timeRange, location,
                        user.getClubID(), "", null, null, "Đang duyệt", "violet", null, 0, null, term);
                activityDAO.addActivity(act);
                session.setAttribute("toastMessage", "Đã tạo hoạt động và gửi CTSV duyệt & xếp phòng");
            }
            String from = request.getParameter("from");
            response.sendRedirect("dashboard".equals(from) ? "MainController?action=Dashboard" : "MainController?action=Activities");
            return;
        }

        // CTSV duyet + xep phong trong
        if ("ApproveActivity".equals(action) && isCTSV) {
            try {
                int activityID = Integer.parseInt(request.getParameter("activityID"));
                int roomID = Integer.parseInt(request.getParameter("roomID"));
                activityDAO.approveWithRoom(activityID, roomID);
                session.setAttribute("toastMessage", "Đã phê duyệt hoạt động & xếp phòng thành công");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Activities");
            return;
        }

        // CLB up link anh minh chung
        if ("SubmitEvidence".equals(action) && isPresident) {
            try {
                int activityID = Integer.parseInt(request.getParameter("activityID"));
                String evidenceLink = request.getParameter("evidenceLink");
                if (evidenceLink != null && !evidenceLink.trim().isEmpty()) {
                    activityDAO.submitEvidence(activityID, evidenceLink.trim());
                    session.setAttribute("toastMessage", "Đã gửi link minh chứng cho CTSV đánh giá");
                }
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Activities");
            return;
        }

        // CTSV cham diem & danh gia hoat dong
        if ("RateActivity".equals(action) && isCTSV) {
            try {
                int activityID = Integer.parseInt(request.getParameter("activityID"));
                int rating = Integer.parseInt(request.getParameter("ctsvRating"));
                String feedback = request.getParameter("ctsvFeedback");
                activityDAO.rateActivity(activityID, rating, feedback);
                session.setAttribute("toastMessage", "Đã lưu đánh giá hoạt động (" + rating + " điểm)");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Activities");
            return;
        }

        // Xoa hoat dong (CLB xoa hoat dong cua minh)
        if ("DeleteActivity".equals(action) && isPresident) {
            try {
                int activityID = Integer.parseInt(request.getParameter("activityID"));
                activityDAO.deleteActivity(activityID);
                session.setAttribute("toastMessage", "Đã xóa hoạt động");
            } catch (NumberFormatException e) {
            }
            response.sendRedirect("MainController?action=Activities");
            return;
        }

        // Quan ly danh sach sinh vien tham gia hoat dong (tinh diem ren luyen)
        if ("Participants".equals(action)) {
            int activityID = Integer.parseInt(request.getParameter("activityID"));
            List<ParticipantDTO> participants = participantDAO.getParticipantsByActivity(activityID);
            request.setAttribute("participants", participants);
            request.setAttribute("activityID", activityID);
            request.setAttribute("activityTitle", request.getParameter("title"));
            request.setAttribute("activeNav", "Activities");
            request.getRequestDispatcher("participants.jsp").forward(request, response);
            return;
        } else if ("AddParticipant".equals(action) && isPresident) {
            int activityID = Integer.parseInt(request.getParameter("activityID"));
            String studentCode = request.getParameter("studentCode");
            String fullName = request.getParameter("fullName");
            int points = 5;
            try {
                points = Integer.parseInt(request.getParameter("pointsAwarded"));
            } catch (NumberFormatException e) {
            }
            if (studentCode != null && fullName != null) {
                participantDAO.addParticipant(new ParticipantDTO(0, activityID, "", studentCode.trim(), fullName.trim(), points, true));
                session.setAttribute("toastMessage", "Đã ghi nhận sinh viên tham gia (+ " + points + " điểm RL)");
            }
            response.sendRedirect("MainController?action=Participants&activityID=" + activityID);
            return;
        } else if ("DeleteParticipant".equals(action) && isPresident) {
            int activityID = Integer.parseInt(request.getParameter("activityID"));
            int participantID = Integer.parseInt(request.getParameter("participantID"));
            participantDAO.deleteParticipant(participantID);
            response.sendRedirect("MainController?action=Participants&activityID=" + activityID);
            return;
        }

        String keyword = request.getParameter("keyword");
        String term = request.getParameter("term");
        Integer filterClubID = scopeClubID;
        String selectedClubID = request.getParameter("clubID");
        if (!isPresident && selectedClubID != null && !selectedClubID.trim().isEmpty()) {
            try {
                filterClubID = Integer.parseInt(selectedClubID);
            } catch (NumberFormatException e) {
            }
        }
        List<ActivityDTO> activities = activityDAO.getActivities(keyword, term, filterClubID);
        List<ClubDTO> clubs = clubDAO.getAllClubs(null);
        List<RoomDTO> rooms = roomDAO.getAllRooms();

        request.setAttribute("activities", activities);
        request.setAttribute("clubs", clubs);
        request.setAttribute("rooms", rooms);
        request.setAttribute("keyword", keyword);
        request.setAttribute("term", term);
        request.setAttribute("selectedClubID", selectedClubID);
        request.setAttribute("activeNav", "Activities");
        request.getRequestDispatcher("activities.jsp").forward(request, response);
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
