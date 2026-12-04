<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Tài chính — CampusCrew</title>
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
              <p class="eyebrow">QUẢN LÝ TÀI CHÍNH</p>
              <h1>Thu chi &amp; Ngân sách CLB</h1>
              <p>Theo dõi nguồn thu tài trợ và chi phí tổ chức sự kiện.</p>
            </div>
            <div class="welcome-actions">
              <button class="primary-button" type="button" data-modal-open="add-finance-modal">+ Ghi nhận giao dịch</button>
            </div>
          </section>

          <section class="stat-grid" style="grid-template-columns: repeat(3, minmax(0, 1fr));">
            <article class="stat-card">
              <div class="stat-icon mint">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <path d="M12 19V5M5 12l7-7 7 7" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Tổng thu</span>
                <b>+ Thu</b>
              </div>
              <div class="stat-value" style="color: var(--mint); font-size: 20px;">
                <fmt:formatNumber value="${totalThu}" pattern="#,###" /> đ
              </div>
              <p>Nguồn thu &amp; tài trợ</p>
            </article>

            <article class="stat-card">
              <div class="stat-icon coral">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <path d="M12 5v14M19 12l-7 7-7-7" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Tổng chi</span>
                <b style="color: var(--coral);">- Chi</b>
              </div>
              <div class="stat-value" style="color: var(--coral); font-size: 20px;">
                <fmt:formatNumber value="${totalChi}" pattern="#,###" /> đ
              </div>
              <p>Chi phí tổ chức</p>
            </article>

            <article class="stat-card">
              <div class="stat-icon violet">
                <svg aria-hidden="true" fill="none" width="21" height="21" viewBox="0 0 24 24" stroke="currentColor" stroke-linecap="round" stroke-linejoin="round" stroke-width="1.8">
                  <rect x="3" y="6" width="18" height="14" rx="3" />
                  <path d="M16 13h5" />
                </svg>
              </div>
              <div class="stat-label">
                <span>Số dư hiện tại</span>
                <b style="color: var(--violet);">Quỹ</b>
              </div>
              <div class="stat-value" style="color: var(--violet); font-size: 20px;">
                <fmt:formatNumber value="${balance}" pattern="#,###" /> đ
              </div>
              <p>Ngân sách khả dụng</p>
            </article>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Lịch sử giao dịch (${financeList.size()})</h2>
              </div>
              <form class="filter-bar" action="MainController" method="GET" style="margin-bottom: 0;">
                <input type="hidden" name="action" value="Finance" />
                <c:if test="${sessionScope.user.roleID == 'CTSV'}">
                  <select name="clubID" onchange="this.form.submit()">
                    <option value="">Tất cả CLB</option>
                    <c:forEach var="c" items="${clubs}">
                      <option value="${c.clubID}" ${selectedClubID == c.clubID ? 'selected' : ''}>${c.clubName}</option>
                    </c:forEach>
                  </select>
                </c:if>
                <select name="txType" onchange="this.form.submit()">
                  <option value="" ${empty txType ? 'selected' : ''}>Tất cả Thu &amp; Chi</option>
                  <option value="THU" ${txType == 'THU' ? 'selected' : ''}>Chỉ khoản THU</option>
                  <option value="CHI" ${txType == 'CHI' ? 'selected' : ''}>Chỉ khoản CHI</option>
                </select>
              </form>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>NGÀY</th>
                    <th>NỘI DUNG</th>
                    <th>CLB</th>
                    <th>DANH MỤC</th>
                    <th>LOẠI</th>
                    <th>SỐ TIỀN</th>
                    <th>TRẠNG THÁI</th>
                    <th>THAO TÁC</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="f" items="${financeList}">
                    <tr>
                      <td>${f.txDate}</td>
                      <td><strong>${f.title}</strong></td>
                      <td>${f.clubName}</td>
                      <td>${f.category}</td>
                      <td>
                        <span class="badge ${f.txType == 'THU' ? 'mint' : 'coral'}">${f.txType}</span>
                      </td>
                      <td><strong><fmt:formatNumber value="${f.amount}" pattern="#,###" /> đ</strong></td>
                      <td><span class="badge violet">${f.status}</span></td>
                      <td>
                        <a class="btn-sm danger" href="MainController?action=DeleteFinance&amp;financeID=${f.financeID}"
                           onclick="return confirm('Xóa giao dịch này?');">Xóa</a>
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

    <div id="add-finance-modal" class="modal-backdrop" hidden>
      <div aria-modal="true" class="modal" role="dialog">
        <h2>Ghi nhận giao dịch mới</h2>
        <p>Nhập thông tin khoản thu hoặc chi của câu lạc bộ.</p>
        <form action="MainController" method="POST">
          <input type="hidden" name="action" value="AddFinance" />
          <label>
            Nội dung giao dịch
            <input name="title" placeholder="Ví dụ: Tài trợ sự kiện F-Code" required />
          </label>
          <div class="form-row">
            <c:if test="${sessionScope.user.roleID == 'CTSV'}">
              <label>
                Câu lạc bộ
                <select name="clubID">
                  <c:forEach var="c" items="${clubs}">
                    <option value="${c.clubID}">${c.clubName}</option>
                  </c:forEach>
                </select>
              </label>
            </c:if>
            <label>
              Danh mục
              <input name="category" placeholder="Sự kiện / Truyền thông" required />
            </label>
          </div>
          <div class="form-row">
            <label>
              Loại giao dịch
              <select name="txType">
                <option value="THU">THU</option>
                <option value="CHI">CHI</option>
              </select>
            </label>
            <label>
              Số tiền (VNĐ)
              <input name="amount" type="number" min="0" step="1000" placeholder="1000000" required />
            </label>
          </div>
          <label>
            Ngày giao dịch
            <input name="txDate" type="date" required />
          </label>
          <div class="modal-actions">
            <button type="button" data-modal-close>Hủy</button>
            <button class="primary-button" type="submit">Lưu giao dịch</button>
          </div>
        </form>
      </div>
    </div>

    <c:if test="${not empty sessionScope.toastMessage}">
      <div class="toast">${sessionScope.toastMessage}</div>
      <c:remove var="toastMessage" scope="session" />
    </c:if>
  </body>
</html>
