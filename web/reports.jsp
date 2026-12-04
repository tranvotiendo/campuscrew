<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Báo cáo &amp; Điểm phong trào — CampusCrew</title>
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
              <p class="eyebrow">BÁO CÁO &amp; ĐIỂM PHONG TRÀO</p>
              <h1>Tổng kết Học kỳ ${term}</h1>
              <p>Xếp hạng Top 5 CLB xuất sắc và bảng điểm phong trào sinh viên.</p>
            </div>
            <div class="welcome-actions">
              <form action="MainController" method="GET" style="display: contents;">
                <input type="hidden" name="action" value="Reports" />
                <select name="term" onchange="this.form.submit()">
                  <option value="Summer 2025" ${term == 'Summer 2025' ? 'selected' : ''}>Summer 2025</option>
                  <option value="Spring 2025" ${term == 'Spring 2025' ? 'selected' : ''}>Spring 2025</option>
                  <option value="Fall 2024" ${term == 'Fall 2024' ? 'selected' : ''}>Fall 2024</option>
                </select>
              </form>
              <a class="primary-button" href="MainController?action=ExportPoints&amp;term=${term}" style="text-decoration: none;">
                Xuất điểm phong trào (CSV)
              </a>
            </div>
          </section>

          <section class="panel" style="margin-bottom: 18px;">
            <div class="panel-heading">
              <div>
                <h2>Top 5 CLB hoạt động xuất sắc trong kỳ</h2>
                <p>Đánh giá định kỳ bởi Phòng CTSV (SRO FPT)</p>
              </div>
            </div>
            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>TOP</th>
                    <th>CÂU LẠC BỘ</th>
                    <th>HOẠT ĐỘNG</th>
                    <th>THÀNH VIÊN</th>
                    <th>ĐIỂM HIỆU SUẤT</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="c" items="${top5Clubs}" varStatus="st">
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

          <section class="panel" style="margin-bottom: 18px;">
            <div class="panel-heading">
              <div>
                <h2>Bảng điểm phong trào sinh viên (${term})</h2>
                <p>Tổng hợp điểm rèn luyện từ các hoạt động đã tham gia</p>
              </div>
            </div>
            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>MSSV</th>
                    <th>HỌ VÀ TÊN</th>
                    <th>SỐ HOẠT ĐỘNG THAM GIA</th>
                    <th>TỔNG ĐIỂM PHONG TRÀO</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="sp" items="${studentPoints}">
                    <tr>
                      <td><strong>${sp.studentCode}</strong></td>
                      <td>${sp.fullName}</td>
                      <td>${sp.activityID} hoạt động</td>
                      <td><span class="badge mint">+${sp.pointsAwarded} điểm</span></td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
          </section>

          <section class="panel">
            <div class="panel-heading">
              <div>
                <h2>Chỉ số KPI Câu lạc bộ (${term})</h2>
              </div>
            </div>
            <div class="table-wrap">
              <table>
                <thead>
                  <tr>
                    <th>CÂU LẠC BỘ</th>
                    <th>HỌC KỲ</th>
                    <th>HOẠT ĐỘNG HOÀN THÀNH</th>
                    <th>BÁO CÁO ĐÃ DUYỆT</th>
                    <th>ĐIỂM ĐÁNH GIÁ</th>
                    <th>TRẠNG THÁI KPI</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="r" items="${reports}">
                    <tr>
                      <td>
                        <div class="club-cell">
                          <span style="background: ${r.color}">${r.clubName.substring(0, 1)}</span>
                          <p>
                            <strong>${r.clubName}</strong>
                            <small>${r.clubType}</small>
                          </p>
                        </div>
                      </td>
                      <td>${r.term}</td>
                      <td>${r.activitiesDone}</td>
                      <td>${r.reportsApproved}</td>
                      <td><strong>${r.trainingPoints}</strong></td>
                      <td>
                        <span class="badge ${r.kpiStatus == 'Đạt KPI' ? 'mint' : 'amber'}">${r.kpiStatus}</span>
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
  </body>
</html>
