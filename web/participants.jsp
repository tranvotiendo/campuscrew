<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Điểm danh &amp; Điểm phong trào — CampusCrew</title>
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
              <p class="eyebrow">ĐIỂM DANH HOẠT ĐỘNG</p>
              <h1>Sinh viên tham gia: ${activityTitle}</h1>
              <p>Danh sách sinh viên được ghi nhận điểm phong trào từ hoạt động.</p>
            </div>
            <div class="welcome-actions">
              <a class="btn-sm" href="MainController?action=Activities">&lsaquo; Quay lại</a>
              <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                <button class="primary-button" type="button" data-modal-open="add-participant-modal">+ Điểm danh sinh viên</button>
              </c:if>
            </div>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Danh sách đã điểm danh (${participants.size()} sinh viên)</h2>
              </div>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>MSSV</th>
                    <th>HỌ VÀ TÊN</th>
                    <th>ĐIỂM PHONG TRÀO</th>
                    <th>TRẠNG THÁI</th>
                    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                      <th>THAO TÁC</th>
                    </c:if>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="p" items="${participants}">
                    <tr>
                      <td><strong>${p.studentCode}</strong></td>
                      <td>${p.fullName}</td>
                      <td><span class="badge mint">+${p.pointsAwarded} điểm</span></td>
                      <td><span class="badge violet">Đã tham gia</span></td>
                      <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                        <td>
                          <a class="btn-sm danger"
                             href="MainController?action=DeleteParticipant&amp;activityID=${activityID}&amp;participantID=${p.participantID}">
                            Xóa
                          </a>
                        </td>
                      </c:if>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
          </section>
        </div>
      </main>
    </div>

    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
      <div id="add-participant-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Điểm danh sinh viên</h2>
          <p>Ghi nhận sinh viên tham gia để cộng điểm phong trào.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddParticipant" />
            <input type="hidden" name="activityID" value="${activityID}" />
            <div class="form-row">
              <label>
                MSSV
                <input name="studentCode" placeholder="Ví dụ: SE180123" required />
              </label>
              <label>
                Điểm phong trào
                <input name="pointsAwarded" type="number" min="1" max="20" value="5" required />
              </label>
            </div>
            <label>
              Họ và tên sinh viên
              <input name="fullName" placeholder="Nguyễn Minh Anh" required />
            </label>
            <div class="modal-actions">
              <button type="button" data-modal-close>Hủy</button>
              <button class="primary-button" type="submit">Xác nhận</button>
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
