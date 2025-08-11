<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
    <script>
        // Function to check if new password and confirm password match
        function validatePasswords() {
            var newPassword = document.getElementById("newPassword").value;
            var confirmPassword = document.getElementById("confirmPassword").value;
            var submitButton = document.getElementById("submitBtn");

            // Enable submit button only if passwords match
            if (newPassword === confirmPassword && newPassword !== "") {
                submitButton.disabled = false;
            } else {
                submitButton.disabled = true;
            }
        }

        // Function to get the token from the URL
        function getTokenFromUrl() {
            const urlParams = new URLSearchParams(window.location.search);
            const token = urlParams.get('token');  // Get the 'token' query parameter
            if (token) {
                document.getElementById("token").value = token;  // Set the token in the input field
            }
        }

        // Call the function on page load to populate the token
        window.onload = function() {
            getTokenFromUrl();
        };
    </script>
</head>
<link rel="stylesheet" href="css/forgotpass.css">

<body>
    <header class="main-header">
        <div class="logo">
            <h1>The AI Translator</h1>
        </div>
        <nav class="nav-links">
            <a href="/login">Login</a>
            <a href="contactus">Contact</a>
        </nav>
    </header>
    <div class="background-image"></div>
    <div class="container">
        <h2>Forgot Password</h2>
        
        <!-- Form to send JWT token -->
        <form action="/f/sendotp" method="post">
            <div id="emailSection">
                <label for="email">Enter your email:</label>
                <input type="email" id="email" name="email" required>
                <button type="submit">Send Reset Link</button>
            </div>
        </form>
        
    
        <!-- Display error message if any -->
<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>
<c:if test="${not empty success}">
    <div class="alert alert-success">${success}</div>
</c:if>
     
    </div>

</body>
</html>