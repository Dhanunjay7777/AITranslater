<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.translate.ml.Model.Consumer" %>
<%
    Consumer co = (Consumer) session.getAttribute("cms");
    if (co == null) {
        response.sendRedirect("sessionexpiry.html");
        return;
    }
    if (!"user".equals(co.getUserRole())) {
        response.sendRedirect("forbidden.html");
        return;
    }
    String userid = co.getUserid() != null ? co.getUserid().toString() : null;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title id="userhome_title">The AI Translator</title>
    <link rel="stylesheet" href="css/consumernav.css">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
</head>
<body>
    <div class="profile-section">
        <div class="dropdown-container">
            <select id="languageSelect">
                <option value="en">🌎 English</option>
                <option value="fr">🇫🇷 French</option>
                <option value="es">🇪🇸 Spanish</option>
                <option value="te">🇮🇳 Telugu</option>
                <option value="hi">🇮🇳 Hindi</option>
            </select>
        </div>
        <span class="user-name"><%= co.getName() %></span>
        <a href="myprofile" class="profile-icon" title="View Profile">
            <% if (co.getProfileurl() != null && !co.getProfileurl().isEmpty()) { %>
                <img src="<%= co.getProfileurl() %>" alt="Profile Image" class="profile-img">
            <% } else { %>
                <i class="fas fa-user-circle"></i>
            <% } %>
        </a>
    </div>

    <div class="sidebar-toggle" onclick="toggleSidebar()">
        <span class="hamburger">≡</span>
    </div>

    <div class="sidebar" id="sidebar">
        <h1 id="userhome_title">The AI Translator</h1>
        <nav>
            <a id="consumer_homelink" href="myhome" title="Go to Home"><i class="fas fa-home"></i> <span class="trans-text">Home</span></a>
            <a id="consumer_texttranslink" href="text" title="Text Translator"><i class="fas fa-font"></i> <span class="trans-text">Text Translator</span></a>
<!--             <a id="consumer_speechlink" href="speech" title="Speech Translator"><i class="fas fa-microphone"></i> <span class="trans-text">Speech Translator</span></a>
 -->            <a id="consumer_imagelink" href="device" title="Scan Translator"><i class="fas fa-image"></i> <span class="trans-text">Image Translator</span></a>
            <a id="consumer_profilelink" href="myprofile" title="View Your Profile"><i class="fas fa-user"></i> <span class="trans-text">My Profile</span></a>
            <% if (userid != null) { %>
                <a id="consumer_changepasslink" href="changepwd" title="Change Your Password"><i class="fas fa-key"></i> <span class="trans-text">Change Password</span></a>
            <% } %>
            <a id="consumer_logoutlink" href="Logout" title="Logout from Your Account"><i class="fas fa-sign-out-alt"></i> <span class="trans-text">Logout</span></a>
        </nav>
    </div>

    <script>
        function toggleSidebar() {
            const sidebar = document.getElementById('sidebar');
            sidebar.classList.toggle('collapsed');
        }
    </script>
    <script src="js/lan.js"></script>
</body>
</html>