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
          <!-- Form to reset password using JWT token -->
        <form action="/f/verifyotp" method="post">
            <input type="hidden" id="token" name="token" required readonly>
            <br><br>
            <label for="newPassword">Enter New Password:</label>
            <input type="password" id="newPassword" name="newPassword" required oninput="validatePasswords()">
            <br><br>
            <label for="confirmPassword">Confirm New Password:</label>
            <input type="password" id="confirmPassword" name="confirmPassword" required oninput="validatePasswords()">
            <br><br>
            <button type="submit" id="submitBtn" disabled>Reset Password</button>
        </form>

        <!-- Display error message if any -->
        <c:if test="${not empty error}">
            <div style="color: red;">
                ${error}
            </div>
        </c:if>
    </div>

</body>
</html>