<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Thành viên — CampusCrew</title>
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
              <p class="eyebrow">NHÂN SỰ CÂU LẠC BỘ</p>
              <h1>Danh sách Thành viên</h1>
              <p>Hồ sơ thành viên, chức vụ và ngày gia nhập câu lạc bộ.</p>
            </div>
            <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
              <div class="welcome-actions">
                <button class="primary-button" type="button" data-modal-open="add-member-modal">+ Thêm thành viên</button>
              </div>
            </c:if>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Thành viên (${members.size()})</h2>
              </div>
              <form class="filter-bar" action="MainController" method="GET" style="margin-bottom: 0;">
                <input type="hidden" name="action" value="Members" />
                <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                  <select name="clubID" onchange="this.form.submit()">
                    <option value="">Tất cả CLB</option>
                    <c:forEach var="c" items="${clubs}">
                      <option value="${c.clubID}" ${selectedClubID == c.clubID ? 'selected' : ''}>${c.clubName}</option>
                    </c:forEach>
                  </select>
                </c:if>
                <input name="keyword" placeholder="Tìm theo tên, MSSV..." value="${keyword}" />
                <button class="btn-sm" type="submit">Lọc</button>
              </form>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>MSSV</th>
                    <th>HỌ VÀ TÊN</th>
                    <th>EMAIL</th>
                    <th>CÂU LẠC BỘ</th>
                    <th>CHỨC VỤ</th>
                    <th>NGÀY GIA NHẬP</th>
                    <th>KỲ THAM GIA</th>
                    <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                      <th>THAO TÁC</th>
                    </c:if>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="m" items="${members}">
                    <tr>
                      <td><strong>${m.studentCode}</strong></td>
                      <td>${m.fullName}</td>
                      <td>${m.email}</td>
                      <td><span class="badge violet">${m.clubName}</span></td>
                      <td>${m.roleName}</td>
                      <td>${m.joinDate}</td>
                      <td>${m.joinTerm}</td>
                      <c:if test="${sessionScope.user.roleID == 'PRESIDENT'}">
                        <td>
                          <a class="btn-sm danger" href="MainController?action=DeleteMember&amp;memberID=${m.memberID}"
                             onclick="return confirm('Xóa thành viên này khỏi CLB?');">Xóa</a>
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
      <div id="add-member-modal" class="modal-backdrop" hidden>
        <div aria-modal="true" class="modal" role="dialog">
          <h2>Thêm thành viên mới</h2>
          <p>Cập nhật thông tin thành viên vào danh sách câu lạc bộ.</p>
          <form action="MainController" method="POST">
            <input type="hidden" name="action" value="AddMember" />
            <div class="form-row">
              <label>
                MSSV
                <input name="studentCode" placeholder="Ví dụ: SE190555" required />
              </label>
              <label>
                Họ và tên
                <input name="fullName" placeholder="Nguyễn Văn A" required />
              </label>
            </div>
            <label>
              Email FPT
              <input name="email" type="email" placeholder="anvse190555@fpt.edu.vn" required />
            </label>
            <div class="form-row">
              <label>
                Chức vụ
                <input name="roleName" value="Thành viên" required />
              </label>
              <label>
                Ngày gia nhập
                <input name="joinDate" type="date" required />
              </label>
            </div>
            <label>
              Kỳ tham gia
              <select name="joinTerm">
                <option value="Summer 2025">Summer 2025</option>
                <option value="Spring 2025">Spring 2025</option>
                <option value="Fall 2024">Fall 2024</option>
              </select>
            </label>
            <div class="modal-actions">
              <button type="button" data-modal-close>Hủy</button>
              <button class="primary-button" type="submit">Thêm thành viên</button>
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
