<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.translate.ml.Model.Consumer" %>
<%
    Consumer consumer = (Consumer) session.getAttribute("cms");
    if (consumer == null) {
        response.sendRedirect("sessionexpiry.html");
        return;
    }
    if (!"user".equals(consumer.getUserRole())) {
        response.sendRedirect("forbidden.html"); // Redirect to forbidden page
        return;
    }
%>
<%@ include file="consumernav.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AI Translator</title>
    <link rel="stylesheet" href="css/userhome.css"/>
    <link rel="stylesheet" href="css/loader.css"/> 
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
</head>
<body>
 
    
    <div class="main-content">
        <div class="hero-section">
            <div class="hero-content">
<h1>
    <span id="userhome_welcome_text">Welcome,</span>
    <span><%= consumer.getName() %></span>!
</h1>

                <p id="userhome_intro">Bridge communication gaps effortlessly with our AI-powered translation system. Translate any language with speed and accuracy.</p>
            </div>
        </div>

        <div class="quote-section">
            <blockquote id="userhome_quote1">
                "Language is the road map of a culture. It tells you where its people come from and where they are going." – Rita Mae Brown
            </blockquote>
            <blockquote id="userhome_quote2">
                "With languages, you are at home anywhere." – Edmund de Waal
            </blockquote>
        </div>

        <div class="features-section">
            <h2 id="userhome_features_title">Why Use AI Translator?</h2>
            <ul class="features-list">
                <li id="userhome_feature1"><i class="material-icons">translate</i> Supports multiple languages in real-time</li>
                <li id="userhome_feature2"><i class="material-icons">speed</i> Instant and accurate translations</li>
                <li id="userhome_feature3"><i class="material-icons">record_voice_over</i> Voice-to-text and text-to-speech capabilities</li>
                <li id="userhome_feature4"><i class="material-icons">devices</i> Works across mobile and web platforms</li>
            </ul>
        </div>

        <footer>
            <p id="userhome_footer">&copy; 2025 AI Translator. All rights reserved.</p>
        </footer>
            <script src="js/loader.js"></script> <!-- Loader JS -->
         <script src="js/lan.js"></script>
    </div>
</body>
</html>
