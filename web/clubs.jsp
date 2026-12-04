<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Câu lạc bộ — CampusCrew</title>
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
              <p class="eyebrow">CÂU LẠC BỘ TRỰC THUỘC</p>
              <h1>Danh sách Câu lạc bộ</h1>
              <p>Thông tin hoạt động, nhân sự và trạng thái vận hành của các CLB.</p>
            </div>
            <c:if test="${sessionScope.user.roleID == 'CTSV'}">
              <div class="welcome-actions">
                <button class="primary-button" type="button" data-modal-open="add-club-modal">+ Thêm câu lạc bộ</button>
              </div>
            </c:if>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Tất cả câu lạc bộ (${clubs.size()})</h2>
              </div>
              <form class="filter-bar" action="MainController" method="GET" style="margin-bottom: 0;">
                <input type="hidden" name="action" value="Clubs" />
                <input name="keyword" placeholder="Tìm theo tên hoặc lĩnh vực..." value="${keyword}" />
                <button class="btn-sm" type="submit">Tìm kiếm</button>
              </form>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>CÂU LẠC BỘ</th>
                    <th>HOẠT ĐỘNG</th>
                    <th>THÀNH VIÊN</th>
                    <th>ĐIỂM</th>
                    <th>TRẠNG THÁI</th>
                    <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                      <th>ĐIỀU CHỈNH TRẠNG THÁI</th>
                    </c:if>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="c" items="${clubs}">
                    <tr>
                      <td>#${c.clubID}</td>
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
                      <td>
                        <span class="badge ${c.status == 'Hoạt động' ? 'mint' : (c.status == 'Tạm ngưng' ? 'amber' : 'coral')}">
                          ${c.status}
                        </span>
                      </td>
                      <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                        <td>
                          <c:if test="${c.status != 'Hoạt động'}">
                            <a class="btn-sm mint" href="MainController?action=SetClubStatus&amp;clubID=${c.clubID}&amp;status=Hoạt động">Kích hoạt</a>
                          </c:if>
                          <c:if test="${c.status == 'Hoạt động'}">
                            <a class="btn-sm" href="MainController?action=SetClubStatus&amp;clubID=${c.clubID}&amp;status=Tạm ngưng">Tạm ngưng</a>
                            <a class="btn-sm danger" href="MainController?action=SetClubStatus&amp;clubID=${c.clubID}&amp;status=Ngừng hoạt động"
                               onclick="return confirm('Chuyển CLB này sang Ngừng hoạt động?');">Ngừng HĐ</a>
                          </c:if>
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

    <c:if test="${sessionScope.user.roleID == 'CTSV'}">
      <div id="add-club-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Thêm câu lạc bộ mới</h2>
          <p>Khởi tạo thông tin câu lạc bộ mới trên hệ thống.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddClub" />
            <label>
              Tên câu lạc bộ
              <input name="clubName" placeholder="Ví dụ: F-Robotics" required />
            </label>
            <div class="form-row">
              <label>
                Lĩnh vực
                <select name="clubType">
                  <option value="Học thuật">Học thuật</option>
                  <option value="Nghệ thuật">Nghệ thuật</option>
                  <option value="Kinh doanh">Kinh doanh</option>
                  <option value="Cộng đồng">Cộng đồng</option>
                  <option value="Thể thao">Thể thao</option>
                </select>
              </label>
              <label>
                Số thành viên
                <input name="membersCount" type="number" min="0" value="25" />
              </label>
            </div>
            <label>
              Màu nhận diện
              <select name="color">
                <option value="#ff765d">Coral</option>
                <option value="#7857e8">Violet</option>
                <option value="#16b89a">Mint</option>
                <option value="#e8a936">Amber</option>
              </select>
            </label>
            <div class="modal-actions">
              <button type="button" data-modal-close>Hủy</button>
              <button class="primary-button" type="submit">Thêm CLB</button>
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
