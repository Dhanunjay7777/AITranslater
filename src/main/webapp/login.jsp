<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login</title> 
    <link rel="stylesheet" href="css/login.css"/>
    <link rel="stylesheet" href="css/loader.css"/> <!-- Loader CSS -->
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <script src="https://accounts.google.com/gsi/client" async defer></script>
    
</head>
<body>

    <header class="main-header">
        <div class="logo">
            <h1 id="userhome_title">The AI Translator</h1>
        </div>
<div class="dropdown-container">
        <select id="languageSelect">
    <option value="en">🌎 English</option>
    <option value="fr">🇫🇷 French</option>
    <option value="es">🇪🇸 Spanish</option>
    <option value="te">🇮🇳 Telugu</option>
    <option value="hi">🇮🇳 Hindi</option>
</select>
    </div>
        <nav class="nav-links">
            <a id="consumer_homelink" href="/">Home</a>
            <a id="consumer_contactlink" href="contactus">Contact</a>
        </nav>

    </header>

    <div class="background-image"></div>

    <div class="container">
        <h2>Login</h2>
        <form action="/consumer/login" method="post">
            <div class="form-group">
                <label id="emailLabel" for="email">Email / Username:</label>
                <input type="text" id="emailPlaceholder" name="first" placeholder="Enter your email or username" required>
            </div>

            <div class="form-group">
                <label id="passwordLabel" for="password">Password:</label>
                <input type="password" id="passwordPlaceholder" name="password" placeholder="Enter your password" required>
            </div>

            <button id="loginBtn" type="submit" class="login-btn">Login</button>

            <div class="google-login">
                <div id="g_id_onload"
                     data-client_id="182833064897-15b9inhccj36ri7j34tjkq0ckh4igiq4.apps.googleusercontent.com"
                     data-context="signin"
                     data-ux_mode="popup"
                     data-callback="handleCredentialResponse"
                     data-auto_prompt="false">
                </div>
             <div class="g_id_signin" data-type="standard" data-theme="outline"></div>
            </div>

            <div class="signup-link">
                <p id="signupText">Don't have an account? <a href="register">Create an account</a></p>
                <p id="forgotPassword">Forgot Password? <a href="forgot-password">Need Help</a></p>
            </div>
        </form>
    </div>
    <div id="alertBox" class="alert error" style="display:none;">
        <span id="alertMessage"></span>
        <div class="progress"></div> <!-- Progress Bar -->
    </div>
    <script src="js/main.js"></script>
    <script src="js/lan.js"></script>

</body>
</html>