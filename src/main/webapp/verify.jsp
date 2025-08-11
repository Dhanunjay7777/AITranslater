<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/verify.css"/>
    <title>OTP Verification</title>
</head>

<body>
<header class="main-header">
    <div class="logo">
        <h1>The AI Translator</h1>
    </div>
</header>

<div class="otp-container">
    <h2>Verify Your OTP</h2>
    <p>Please enter the 6-digit OTP sent to your registered email/phone.</p>

    <!-- Displaying Error or Success Messages from URL -->
    <c:if test="${param.error != null}">
        <div class="error-message">${param.error}</div>
    </c:if>
    <c:if test="${param.msg != null}">
        <div class="success-message">${param.msg}</div>
    </c:if>

    <form action="consumer/verify" method="POST">
        <div class="otp-input-container">
            <input 
                type="text" 
                name="otp" 
                class="otp-input-box" 
                maxlength="6" 
                placeholder="Enter 6-digit OTP" 
                required 
                pattern="\d{6}" 
                title="Please enter a valid 6-digit OTP">
        </div>
        <button type="submit" class="btn-verify">Verify</button>
    </form>
</div>


</body>
</html>
