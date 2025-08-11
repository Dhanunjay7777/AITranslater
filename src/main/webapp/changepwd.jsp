<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.translate.ml.Model.Consumer" %>
<%
    Consumer consumer = (Consumer) session.getAttribute("cms");
    if (consumer == null) {
        response.sendRedirect("sessionexpiry.html");
        return;
    }
    if (!"user".equals(consumer.getUserRole())) {
        response.sendRedirect("forbidden.html");
        return;
    }
%>
<%@ include file="consumernav.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Change Password</title>
    <link rel="stylesheet" href="css/changepwd.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
    <div class="change-password-form">
        <h2>Change Password</h2>
        <form action="/consumer/changepwd" method="post">
            <label for="currentPassword">Current Password</label>
            <input type="password" id="currentPassword" name="currentpwd" required>
            <label for="newPassword">New Password</label>
            <input type="password" id="newPassword" name="newpwd" required>
            <button type="submit">Submit</button>
        </form>
    </div>
    <div id="alertBox">
        <div id="alertMessage"></div>
        <div class="progress"></div>
    </div>

      <script src="js/change.js"></script>
  
</body>
</html>