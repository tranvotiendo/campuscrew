<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (session.getAttribute("user") != null) {
        response.sendRedirect("MainController?action=Dashboard");
    } else {
        response.sendRedirect("login.jsp");
    }
%>
