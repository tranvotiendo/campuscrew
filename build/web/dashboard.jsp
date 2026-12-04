<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Tổng quan — CampusCrew</title>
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
              <p class="eyebrow">${sessionScope.user.roleID == 'CTSV' ? 'TỔNG QUAN SRO / CTSV' : 'TỔNG QUAN CÂU LẠC BỘ'}</p>
              <h1>Xin chào, ${sessionScope.user.fullName}!</h1>
              <p>
                <c:choose>
                  <c:when test="${sessionScope.user.roleID == 'CTSV'}">
                    Theo dõi hoạt động, điều phối phòng trống và tổng hợp điểm phong trào học kỳ ${term}.
                  </c:when>
                  <c:otherwise>
                    Theo dõi hoạt động, thành viên và các đầu việc trọng tâm trong kỳ ${term}.
                  </c:otherwise>
                </c:choose>
              </p>
            </div>
            <div class="welcome-actions">
              <form action="MainController" method="GET" style="display: contents;">
                <input type="hidden" name="action" value="Dashboard" />
                <select name="term" aria-label="Chọn học kỳ" onchange="this.form.submit()">
                  <option value="Summer 2025" ${term == 'Summer 2025' ? 'selected' : ''}>Summer 2025</option>
                  <option value="Spring 2025" ${term == 'Spring 2025' ? 'selected' : ''}>Spring 2025</option>
                  <option value="Fall 2024" ${term == 'Fall 2024' ? 'selected' : ''}>Fall 2024</option>
                </select>
              </form>
              <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                <button id="open-create-modal" class="primary-button" type="button">
                  <svg aria-hidden="true" fill="none" width="18" height="18" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                    <path d="M12 5v14M5 12h14" />
                  </svg>
                  Tạo hoạt động
                </button>
              </c:if>
              <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                <a class="primary-button" href="MainController?action=ExportPoints&amp;term=${term}" style="text-decoration: none;">
                  Xuất điểm phong trào (CSV)
                </a>
              </c:if>
            </div>
          </section>

          <section class="stat-grid">
            <article class="stat-card">
              <div class="stat-icon coral">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <path d="M4 4h6v6H4zM14 4h6v6h-6zM4 14h6v6H4zM14 14h6v6h-6z" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Tổng câu lạc bộ</span>
                <b>FPTU</b>
              </div>
              <div class="stat-value">${clubCount}</div>
              <p><strong>${clubCount}</strong> CLB trực thuộc</p>
            </article>

            <article class="stat-card">
              <div class="stat-icon violet">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" />
                  <circle cx="9" cy="7" r="4" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Thành viên</span>
                <b>Hồ sơ</b>
              </div>
              <div class="stat-value">${memberCount}</div>
              <p><strong>${memberCount}</strong> thành viên hiện tại</p>
            </article>

            <article class="stat-card">
              <div class="stat-icon mint">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <rect x="3" y="5" width="18" height="16" rx="3" />
                  <path d="M8 3v4M16 3v4M3 10h18" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Hoạt động ${term}</span>
                <b>Sự kiện</b>
              </div>
              <div class="stat-value">${activityCount}</div>
              <p><strong>${confirmedActivities}</strong> đã xác nhận</p>
            </article>

            <article class="stat-card">
              <div class="stat-icon amber">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <path d="M7 3h7l4 4v14H7z" />
                </svg>
              </div>
              <div class="stat-label">
                <span>${sessionScope.user.roleID == 'CTSV' ? 'Phòng trống SRO' : 'Task hoàn thành'}</span>
                <em>${sessionScope.user.roleID == 'CTSV' ? 'Sẵn sàng' : 'CLB'}</em>
              </div>
              <div class="stat-value">
                ${sessionScope.user.roleID == 'CTSV' ? rooms.size() : completedTasks}
              </div>
              <p>
                <c:choose>
                  <c:when test="${sessionScope.user.roleID == 'CTSV'}">
                    <strong>${pendingApprovals}</strong> yêu cầu chờ duyệt
                  </c:when>
                  <c:otherwise>
                    <strong>${completedTasks}/${tasks.size()}</strong> task hoàn thành
                  </c:otherwise>
                </c:choose>
              </p>
            </article>
          </section>

          <div class="dashboard-grid">
            <section class="panel activity-panel">
              <div class="panel-heading">
                <div>
                  <h2>Hoạt động ${term}</h2>
                  <p>Lịch trình và trạng thái phê duyệt</p>
                </div>
                <a class="btn-sm" href="MainController?action=Activities">Xem tất cả &rsaquo;</a>
              </div>

              <div class="event-list">
                <c:forEach var="act" items="${activities}" end="2">
                  <article class="event-row">
                    <div class="date-card ${act.tone}">
                      <strong>${act.dayPart}</strong>
                      <span>${act.monthPart}</span>
                    </div>
                    <div class="event-info">
                      <span class="status ${act.tone}">${act.status}</span>
                      <h3>${act.title}</h3>
                      <p>
                        ${act.timeRange} <i></i>
                        <c:choose>
                          <c:when test="${not empty act.roomName}">${act.roomName}</c:when>
                          <c:otherwise>${act.location} (Chờ xếp phòng)</c:otherwise>
                        </c:choose>
                      </p>
                    </div>
                    <a class="row-more" href="MainController?action=Activities" title="Chi tiết">&bull;&bull;&bull;</a>
                  </article>
                </c:forEach>
              </div>
            </section>

            <section class="panel progress-panel">
              <div class="panel-heading">
                <div>
                  <h2>Tiến độ học kỳ</h2>
                  <p>${term}</p>
                </div>
              </div>
              <div class="progress-content">
                <div class="progress-ring" style="--progress: ${progressPercent}%">
                  <div>
                    <strong>${progressPercent}%</strong>
                    <span>Đã xác nhận</span>
                  </div>
                </div>
                <div class="progress-legend">
                  <div>
                    <span class="dot coral"></span>
                    <p>Hoạt động đã duyệt<strong>${confirmedActivities} / ${activityCount}</strong></p>
                  </div>
                  <div>
                    <span class="dot violet"></span>
                    <p>Phòng trống SRO<strong>${rooms.size()} phòng</strong></p>
                  </div>
                  <div>
                    <span class="dot mint"></span>
                    <p>Yêu cầu chờ duyệt<strong>${pendingApprovals} hồ sơ</strong></p>
                  </div>
                </div>
              </div>
            </section>

            <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
              <section class="panel task-panel">
                <div class="panel-heading">
                  <div>
                    <h2>Task cần hoàn thiện</h2>
                    <p>${completedTasks}/${tasks.size()} task đã xong</p>
                  </div>
                  <a class="btn-sm" href="MainController?action=Tasks">Quản lý &rsaquo;</a>
                </div>
                <div class="task-list">
                  <c:forEach var="t" items="${tasks}" end="3">
                    <article class="task-row ${t.done ? 'done' : ''}">
                      <a class="task-check" href="MainController?action=ToggleTask&amp;taskID=${t.taskID}&amp;from=dashboard" aria-label="Đổi trạng thái">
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
                    </article>
                  </c:forEach>
                </div>
              </section>
            </c:if>

            <c:if test="${sessionScope.user.roleID == 'CTSV'}">
              <section class="panel task-panel">
                <div class="panel-heading">
                  <div>
                    <h2>Lịch phòng trống SRO</h2>
                    <p>Danh sách phòng sẵn sàng điều phối</p>
                  </div>
                  <a class="btn-sm" href="MainController?action=Activities">Xếp phòng &rsaquo;</a>
                </div>
                <div class="room-list">
                  <c:forEach var="rm" items="${rooms}">
                    <div class="room-row">
                      <div>
                        <h3>${rm.roomName} &bull; ${rm.building}</h3>
                        <p>Sức chứa: ${rm.capacity} người</p>
                      </div>
                      <span class="badge mint">${rm.status}</span>
                    </div>
                  </c:forEach>
                </div>
              </section>
            </c:if>

            <section class="panel approval-panel">
              <div class="panel-heading">
                <div>
                  <h2>${sessionScope.user.roleID == 'CTSV' ? 'Chờ CTSV phê duyệt' : 'Hồ sơ gửi SRO'}</h2>
                  <p>Minh chứng và đề xuất mới nhất</p>
                </div>
                <span class="count-badge">${pendingApprovals}</span>
              </div>

              <c:forEach var="ap" items="${approvals}" end="2">
                <article class="approval-item">
                  <div class="club-icon fcode">${ap.clubCode}</div>
                  <div>
                    <h3>${ap.clubName}</h3>
                    <p>${ap.requestType}</p>
                  </div>
                  <span>${ap.status}</span>
                </article>
              </c:forEach>

              <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                <a class="approval-button" href="MainController?action=Approvals" style="text-decoration: none;">
                  Xử lý yêu cầu &rsaquo;
                </a>
              </c:if>
            </section>

            <section class="panel ranking-panel">
              <div class="panel-heading">
                <div>
                  <h2>Top 5 CLB hoạt động xuất sắc trong kỳ</h2>
                  <p>Bảng xếp hạng đánh giá bởi Phòng CTSV (SRO FPT)</p>
                </div>
                <a class="btn-sm" href="MainController?action=Reports">Báo cáo &amp; Điểm PT &rsaquo;</a>
              </div>
              <div class="table-wrap">
                <table>
                  <thead>
                    <tr>
                      <th>TOP</th>
                      <th>CÂU LẠC BỘ</th>
                      <th>HOẠT ĐỘNG</th>
                      <th>THÀNH VIÊN</th>
                      <th>ĐIỂM ĐÁNH GIÁ</th>
                    </tr>
                  </thead>
                  <tbody>
                    <c:forEach var="c" items="${clubs}" varStatus="st">
                      <tr>
                        <td><span class="rank">0${st.index + 1}</span></td>
                        <td>
                          <div class="club-cell">
                            <span style="background: ${c.color}">${c.clubName.substring(0, 1)}</span>
                            <p>
                              <strong>${c.clubName}</strong>
                              <small>${c.clubType}</small>
                            </p>
                          </div>
                        </td>
                        <td>${c.eventsCount} hoạt động</td>
                        <td>${c.membersCount}</td>
                        <td>
                          <div class="score">
                            <div><span style="width: ${c.score}%; background: ${c.color}"></span></div>
                            <strong>${c.score}</strong>
                          </div>
                        </td>
                      </tr>
                    </c:forEach>
                  </tbody>
                </table>
              </div>
            </section>
          </div>
        </div>
      </main>
    </div>

    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
      <div id="create-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Tạo hoạt động mới</h2>
          <p>Gửi đề xuất hoạt động để CTSV phê duyệt và xếp phòng.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddActivity" />
            <input type="hidden" name="from" value="dashboard" />
            <input type="hidden" name="term" value="${term}" />
            <label>
              Tên hoạt động
              <input name="title" placeholder="Ví dụ: Workshop kỹ năng lãnh đạo" required />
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
            <label>
              Địa điểm đề xuất
              <input name="location" placeholder="Ví dụ: Hội trường B hoặc Sảnh Alpha" required />
            </label>
            <div class="modal-actions">
              <button id="cancel-create-modal" type="button">Hủy</button>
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
