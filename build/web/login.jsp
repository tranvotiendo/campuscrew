<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="vi">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Đăng nhập — CampusCrew</title>
    <link rel="icon" href="favicon.png" />
    <link rel="stylesheet" href="css/style.css" />
  </head>
  <body>
    <div class="login-shell">
      <div class="login-card">
        <div class="brand">
          <div class="brand-mark">
            <span></span>
            <span></span>
            <span></span>
          </div>
          <span>CampusCrew</span>
        </div>

        <h1>Đăng nhập hệ thống</h1>
        <p>Cổng quản lý Câu lạc bộ, Hoạt động &amp; Điểm phong trào FPTU.</p>

        <c:if test="${not empty sessionScope.loginError}">
          <div class="login-error">${sessionScope.loginError}</div>
          <c:remove var="loginError" scope="session" />
        </c:if>

        <form class="login-form" action="MainController" method="POST">
          <input type="hidden" name="action" value="Login" />
          <label>
            Tài khoản
            <input name="username" type="text" placeholder="Ví dụ: sro-hcm hoặc fcode" required autofocus />
          </label>
          <label>
            Mật khẩu
            <input name="password" type="password" placeholder="Nhập mật khẩu" required />
          </label>
          <button class="primary-button" type="submit" style="width: 100%; justify-content: center; margin-top: 6px;">
            Đăng nhập
          </button>
        </form>

        <p class="login-hint">
          CTSV (SRO_HCM): <strong>sro-hcm</strong> / <strong>admin123</strong><br />
          CLB FCode: <strong>fcode</strong> / <strong>12345</strong>
        </p>
      </div>
    </div>
  </body>
</html>
