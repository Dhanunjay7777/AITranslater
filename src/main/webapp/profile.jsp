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
    <title>User Profile</title>
    <link rel="stylesheet" href="css/profile.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <script>
        function previewImage(event) {
            var file = event.target.files[0];
            if (file) {
                var reader = new FileReader();
                reader.onload = function(e) {
                    document.getElementById('profileImage').src = e.target.result;
                    document.getElementById('profileImageForm').submit();
                };
                reader.readAsDataURL(file);
            }
        }
    </script>
</head>
<body>
    <div class="content">
        <h2 class="title">User Profile</h2>

        <div class="profile-header">
            <form id="profileImageForm" action="consumer/updateimage" method="post" enctype="multipart/form-data">
                <div class="profile-image" onclick="document.getElementById('fileInput').click()">
                    <img id="profileImage" 
                         src="<%= (consumer != null && consumer.getProfileurl() != null && !consumer.getProfileurl().isEmpty()) ? consumer.getProfileurl() : "profile/default.png" %>" 
                         alt="Profile Image">
                    <div class="camera-icon">
                        <i class="fas fa-camera"></i>
                    </div>
                </div>
                <input type="file" id="fileInput" name="profileImage" style="display:none;" accept="image/*" onchange="previewImage(event)">
            </form>
        </div>

       <%--  <div class="profile-info">
            <div><span class="field">User ID:</span> <span class="value"><%= (consumer != null) ? consumer.getUserid() : "N/A" %></span></div>
            <div><span class="field">Full Name:</span> <span class="value"><%= (consumer != null) ? consumer.getName() : "N/A" %></span></div>
            <div><span class="field">Email:</span> <span class="value"><%= (consumer != null) ? consumer.getEmail() : "N/A" %></span></div>
            <div><span class="field">Contact Number:</span> <span class="value"><%= (consumer != null) ? consumer.getContactno() : "N/A" %></span></div>
            <div><span class="field">Date of Birth:</span> <span class="value"><%= (consumer != null) ? consumer.getDateOfBirth() : "N/A" %></span></div>
            <div><span class="field">Gender:</span> <span class="value"><%= (consumer != null) ? consumer.getGender() : "N/A" %></span></div>
        </div> --%>
       <div class="profile-info">
    <div><span class="field">User ID:</span> <span class="value"><%= (consumer != null && consumer.getUserid() != null) ? consumer.getUserid() : "-" %></span></div>
    <div><span class="field">Full Name:</span> <span class="value"><%= (consumer != null && consumer.getName() != null) ? consumer.getName() : "-" %></span></div>
    <div><span class="field">Email:</span> <span class="value"><%= (consumer != null && consumer.getEmail() != null) ? consumer.getEmail() : "-" %></span></div>
    <div><span class="field">Contact Number:</span> <span class="value"><%= (consumer != null && consumer.getContactno() != null) ? consumer.getContactno() : "-" %></span></div>
    <div><span class="field">Date of Birth:</span> <span class="value"><%= (consumer != null && consumer.getDateOfBirth() != null) ? consumer.getDateOfBirth() : "-" %></span></div>
    <div><span class="field">Gender:</span> <span class="value"><%= (consumer != null && consumer.getGender() != null) ? consumer.getGender() : "-" %></span></div>
</div>
       
        
    </div>
</body>
</html>