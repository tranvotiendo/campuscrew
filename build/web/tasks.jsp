<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Task cần hoàn thiện — CampusCrew</title>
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
              <p class="eyebrow">CÔNG VIỆC CÂU LẠC BỘ</p>
              <h1>Task cần hoàn thiện (${completedCount}/${tasks.size()})</h1>
              <p>Phân công và theo dõi tiến độ các đầu việc của ban điều hành CLB.</p>
            </div>
            <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
              <div class="welcome-actions">
                <button class="primary-button" type="button" data-modal-open="add-task-modal">+ Thêm task</button>
              </div>
            </c:if>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Danh sách công việc</h2>
              </div>
            </div>

            <div class="task-list">
              <c:forEach var="t" items="${tasks}">
                <article class="task-row ${t.done ? 'done' : ''}">
                  <a class="task-check" href="MainController?action=ToggleTask&amp;taskID=${t.taskID}" aria-label="Đổi trạng thái">
                    <c:if test="${t.done}">
                      <svg aria-hidden="true" fill="none" width="14" height="14" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                        <path d="m5 12 4 4L19 6" />
                      </svg>
                    </c:if>
                  </a>
                  <div class="task-copy">
                    <h3>${t.title}</h3>
                    <p>Phụ trách: <strong>${t.ownerName}</strong></p>
                  </div>
                  <span class="due ${t.urgent ? 'urgent' : ''}">${t.dueDateLabel}</span>
                  <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                    <a class="btn-sm danger" href="MainController?action=DeleteTask&amp;taskID=${t.taskID}"
                       onclick="return confirm('Xóa công việc này?');">Xóa</a>
                  </c:if>
                </article>
              </c:forEach>
            </div>
          </section>
        </div>
      </main>
    </div>

    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
      <div id="add-task-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Thêm task mới</h2>
          <p>Giao đầu việc mới cho thành viên phụ trách trong CLB.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddTask" />
            <label>
              Nội dung công việc
              <input name="title" placeholder="Ví dụ: Gửi email mời diễn giả" required />
            </label>
            <div class="form-row">
              <label>
                Người phụ trách
                <input name="ownerName" placeholder="Ví dụ: Minh Anh" required />
              </label>
              <label>
                Hạn hoàn thành
                <input name="dueDateLabel" placeholder="Hôm nay hoặc 25/06" required />
              </label>
            </div>
            <label style="flex-direction: row; align-items: center; gap: 8px;">
              <input name="isUrgent" type="checkbox" style="width: 16px; height: 16px;" />
              Đánh dấu ưu tiên gấp
            </label>
            <div class="modal-actions">
              <button type="button" data-modal-close>Hủy</button>
              <button class="primary-button" type="submit">Thêm task</button>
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
