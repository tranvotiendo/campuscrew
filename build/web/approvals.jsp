<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Phê duyệt CTSV — CampusCrew</title>
    <link rel="icon" href="favicon.png" />
    <link rel="stylesheet" href="css/style.css" />
  </head>
  <body>
    <div class="app-shell">
      <%@include file="WEB-INF/jspf/sidebar.jspf" %>
      <main class="main-content">
        <%@include file="WEB-INF/jspf/topbar.jspf" %>

        <div class="content-wrap">
          <section class="welcome-row">
            <div>
              <p class="eyebrow">TRUNG TÂM PHÊ DUYỆT</p>
              <h1>Hồ sơ chờ CTSV duyệt</h1>
              <p>Kiểm tra minh chứng hoạt động, báo cáo chi phí và đề xuất từ các CLB.</p>
            </div>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Danh sách yêu cầu (${approvals.size()})</h2>
              </div>
            </div>

            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>CÂU LẠC BỘ</th>
                    <th>LOẠI YÊU CẦU</th>
                    <th>THỜI GIAN GỬI</th>
                    <th>TRẠNG THÁI</th>
                    <th>XỬ LÝ</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="ap" items="${approvals}">
                    <tr>
                      <td>#${ap.approvalID}</td>
                      <td><strong>${ap.clubName}</strong></td>
                      <td>${ap.requestType}</td>
                      <td>${ap.submittedAgo}</td>
                      <td>
                        <span class="badge ${ap.status == 'Đã duyệt' ? 'mint' : (ap.status == 'Từ chối' ? 'coral' : 'amber')}">
                          ${ap.status}
                        </span>
                      </td>
                      <td>
                        <a class="btn-sm mint" href="MainController?action=HandleApproval&amp;approvalID=${ap.approvalID}&amp;status=Đã duyệt">Duyệt</a>
                        <a class="btn-sm danger" href="MainController?action=HandleApproval&amp;approvalID=${ap.approvalID}&amp;status=Từ chối">Từ chối</a>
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

    <c:if test="${not empty sessionScope.toastMessage}">
      <div class="toast">${sessionScope.toastMessage}</div>
      <c:remove var="toastMessage" scope="session" />
    </c:if>
  </body>
</html>
