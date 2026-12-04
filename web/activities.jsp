<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Hoạt động — CampusCrew</title>
    <link rel="icon" href="favicon.png" />
    <link rel="stylesheet" href="css/style.css" />
    <script src="js/app.js" defer></script>
  </head>
  <body>
    <div class="app-shell">
      <%@include file="WEB-INF/jspf/sidebar.jspf" %>
      <main class="main-content">
        <%@include file="WEB-INF/jspf/topbar.jspf" %>

        <div class="content-wrap">
          <section class="welcome-row">
            <div>
              <p class="eyebrow">LỊCH TRÌNH &amp; PHÊ DUYỆT</p>
              <h1>Hoạt động Câu lạc bộ</h1>
              <p>Theo dõi tiến độ tổ chức, điều phối phòng và đánh giá minh chứng sự kiện.</p>
            </div>
            <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
              <div class="welcome-actions">
                <button class="primary-button" type="button" data-modal-open="add-activity-modal">+ Tạo hoạt động</button>
              </div>
            </c:if>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Danh sách hoạt động (${activities.size()})</h2>
              </div>
              <form class="filter-bar" action="MainController" method="GET" style="margin-bottom: 0;">
                <input type="hidden" name="action" value="Activities" />
                <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                  <select name="clubID" onchange="this.form.submit()">
                    <option value="">Tất cả CLB</option>
                    <c:forEach var="c" items="${clubs}">
                      <option value="${c.clubID}" ${selectedClubID == c.clubID ? 'selected' : ''}>${c.clubName}</option>
                    </c:forEach>
                  </select>
                </c:if>
                <select name="term" onchange="this.form.submit()">
                  <option value="" ${empty term ? 'selected' : ''}>Tất cả học kỳ</option>
                  <option value="Summer 2025" ${term == 'Summer 2025' ? 'selected' : ''}>Summer 2025</option>
                  <option value="Spring 2025" ${term == 'Spring 2025' ? 'selected' : ''}>Spring 2025</option>
                  <option value="Fall 2024" ${term == 'Fall 2024' ? 'selected' : ''}>Fall 2024</option>
                </select>
                <input name="keyword" placeholder="Tìm hoạt động..." value="${keyword}" />
                <button class="btn-sm" type="submit">Lọc</button>
              </form>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>NGÀY &amp; GIỜ</th>
                    <th>TÊN HOẠT ĐỘNG</th>
                    <th>CLB</th>
                    <th>PHÒNG TỔ CHỨC</th>
                    <th>TRẠNG THÁI</th>
                    <th>CHI TIẾT</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="act" items="${activities}">
                    <tr>
                      <td>
                        <strong>${act.eventDate}</strong><br />
                        <small>${act.timeRange}</small>
                      </td>
                      <td><strong>${act.title}</strong></td>
                      <td>${act.clubName}</td>
                      <td>
                        <c:choose>
                          <c:when test="${not empty act.roomName}">
                            <span class="badge mint">${act.roomName}</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge amber">Chưa xếp phòng</span>
                          </c:otherwise>
                        </c:choose>
                      </td>
                      <td><span class="badge ${act.tone}">${act.status}</span></td>
                      <td>
                        <button
                          class="btn-sm"
                          type="button"
                          data-activity-detail
                          data-id="${act.activityID}"
                          data-title="${fn:escapeXml(act.title)}"
                          data-club="${fn:escapeXml(act.clubName)}"
                          data-date="${act.eventDate}"
                          data-time="${act.timeRange}"
                          data-location="${fn:escapeXml(act.location)}"
                          data-room="${not empty act.roomName ? fn:escapeXml(act.roomName) : 'Chưa xếp phòng'}"
                          data-status="${act.status}"
                          data-evidence="${fn:escapeXml(act.evidenceLink)}"
                          data-rating="${act.ctsvRating}"
                          data-feedback="${fn:escapeXml(act.ctsvFeedback)}"
                        >
                          Chi tiết &rsaquo;
                        </button>
                      </td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
          </section>
        </div>
      </main>
    </div>

    <!-- Modal: Chi tiet hoat dong -->
    <div id="activity-detail-modal" class="modal-backdrop" hidden>
      <div aria-modal="true" class="modal modal-wide" role="dialog">
        <h2 id="dt-title">Chi tiết hoạt động</h2>
        <p id="dt-club" style="margin-bottom: 14px;"></p>

        <div class="detail-grid">
          <div class="detail-item">
            <span>Ngày &amp; Giờ</span>
            <strong id="dt-datetime"></strong>
          </div>
          <div class="detail-item">
            <span>Trạng thái</span>
            <strong id="dt-status"></strong>
          </div>
          <div class="detail-item">
            <span>Địa điểm đề xuất</span>
            <strong id="dt-location"></strong>
          </div>
          <div class="detail-item">
            <span>Phòng được xếp</span>
            <strong id="dt-room"></strong>
          </div>
          <div class="detail-item">
            <span>Minh chứng sự kiện</span>
            <a id="dt-evidence-link" class="btn-sm mint" href="#" target="_blank" hidden>Mở ảnh minh chứng</a>
            <strong id="dt-evidence-empty">Chưa cập nhật</strong>
          </div>
          <div class="detail-item">
            <span>Đánh giá từ CTSV</span>
            <strong id="dt-rating"></strong>
          </div>
        </div>

        <div style="display: flex; gap: 8px; flex-wrap: wrap;">
          <a id="dt-participants-link" class="btn-sm" href="#">
            Danh sách điểm danh &amp; Điểm phong trào &rsaquo;
          </a>
          <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
            <a id="dt-delete-link" class="btn-sm danger" href="#" onclick="return confirm('Xóa hoạt động này?');">
              Xóa hoạt động
            </a>
          </c:if>
        </div>

        <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
          <div class="detail-section">
            <h3>Cập nhật link ảnh minh chứng</h3>
            <form action="MainController" method="POST" style="display: flex; gap: 8px;">
              <input type="hidden" name="action" value="SubmitEvidence" />
              <input type="hidden" name="activityID" data-fill-activity-id />
              <input id="dt-evidence-input" name="evidenceLink" placeholder="Dán liên kết Google Drive / ảnh minh chứng..." required style="flex: 1;" />
              <button class="primary-button" type="submit">Gửi CTSV</button>
            </form>
          </div>
        </c:if>

        <c:if test="${sessionScope.user.roleID == 'CTSV'}">
          <div id="dt-approve-box" class="detail-section">
            <h3>Phê duyệt &amp; Xếp phòng trống</h3>
            <form action="MainController" method="POST" style="display: flex; gap: 8px; align-items: center;">
              <input type="hidden" name="action" value="ApproveActivity" />
              <input type="hidden" name="activityID" data-fill-activity-id />
              <select name="roomID" style="flex: 1;">
                <c:forEach var="rm" items="${rooms}">
                  <option value="${rm.roomID}">${rm.roomName} — ${rm.building} (${rm.capacity} chỗ)</option>
                </c:forEach>
              </select>
              <button class="primary-button" type="submit">Duyệt &amp; Xếp phòng</button>
            </form>
          </div>

          <div class="detail-section">
            <h3>Đánh giá hoạt động (CTSV)</h3>
            <form action="MainController" method="POST" class="inline-form-grid">
              <input type="hidden" name="action" value="RateActivity" />
              <input type="hidden" name="activityID" data-fill-activity-id />
              <label>
                Điểm (0 - 100)
                <input id="dt-rating-input" name="ctsvRating" type="number" min="0" max="100" required />
              </label>
              <label>
                Nhận xét
                <input id="dt-feedback-input" name="ctsvFeedback" placeholder="Nhận xét chất lượng tổ chức..." />
              </label>
              <button class="primary-button" type="submit">Lưu đánh giá</button>
            </form>
          </div>
        </c:if>

        <div class="modal-actions">
          <button type="button" data-modal-close>Đóng</button>
        </div>
      </div>
    </div>

    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
      <div id="add-activity-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Tạo hoạt động mới</h2>
          <p>Gửi đề xuất hoạt động để CTSV phê duyệt và xếp phòng.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddActivity" />
            <label>
              Tên hoạt động
              <input name="title" placeholder="Ví dụ: Workshop AI for Students" required />
            </label>
            <div class="form-row">
              <label>
                Ngày tổ chức
                <input name="eventDate" type="date" required />
              </label>
              <label>
                Khung giờ
                <input name="timeRange" value="18:00 - 20:30" required />
              </label>
            </div>
            <div class="form-row">
              <label>
                Địa điểm đề xuất
                <input name="location" placeholder="Hội trường B / Sảnh Alpha" required />
              </label>
              <label>
                Học kỳ
                <select name="term">
                  <option value="Summer 2025">Summer 2025</option>
                  <option value="Spring 2025">Spring 2025</option>
                  <option value="Fall 2024">Fall 2024</option>
                </select>
              </label>
            </div>
            <div class="modal-actions">
              <button type="button" data-modal-close>Hủy</button>
              <button class="primary-button" type="submit">Gửi CTSV duyệt</button>
            </div>
          </form>
        </div>
      </div>
    </c:if>

    <c:if test="${not empty sessionScope.toastMessage}">
      <div class="toast">${sessionScope.toastMessage}</div>
      <c:remove var="toastMessage" scope="session" />
    </c:if>
  </body>
</html>
