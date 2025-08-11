<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Customer Form</title>
    <link rel="stylesheet" href="css/register.css">
</head>
<body>
    <header class="header">
        <h1>The AI Translator</h1>
        <nav>
          <a href="/">Home</a>
          <a href="login">Login</a>
          <a href="contact">Contact</a>
        </nav>
      </header>
  
    <form action="/consumer/register" method="POST" enctype="multipart/form-data" onsubmit="return validateForm()">
        <div class="main-container">
            <h2>Customer Registration Form</h2>

            <div class="form-container">
                <div class="form-section">
                    <label for="username">User Name:</label>
                    <input type="text" id="username" name="username" required>

                    <label for="email">Email:</label>
                    <input type="email" id="email" name="email" required>
                    <div id="emailError" class="error-message">Please enter a valid email address (e.g., user@gmail.com).</div>

                    <label for="fullname">Full Name:</label>
                    <input type="text" id="fullname" name="fullname" required>

                    <label for="contactno">Contact Number:</label>
                    <input type="number" id="contactno" name="contactno" required>
                    <div id="contactnoError" class="error-message">Contact number must be exactly 10 digits.</div>

                    <label for="profile_photo" class="photo-label">Profile Photo:</label>
                    <input type="file" id="profile_photo" name="profile_photo" accept="image/*" required class="photo-input">
                    <span id="uploadMessage" class="upload-message"></span> <!-- Placeholder for the success message -->
                </div>

                <div class="form-section">
                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" required>
                    <div id="passwordError" class="error-message">Password must be at least 8 characters long.</div>

                    <label for="confirmpassword">Confirm Password:</label>
                    <input type="password" id="confirmpassword" name="confirmpassword" required>
                    <div id="confirmpasswordError" class="error-message">Passwords must match.</div>

                    <label for="dob">Date of Birth:</label>
                    <input type="date" id="dob" name="dob" required>

                    <label for="gender">Gender:</label>
                    <select id="gender" name="gender" required>
                        <option value="male">Male</option>
                        <option value="female">Female</option>
                        <option value="other">Other</option>
                    </select>

                    <label for="terms" style="display: inline-flex; align-items: center;">
                        <input type="checkbox" id="terms" name="terms" value="yes" style="margin-right: 10px;"  required>
                        I agree to the terms and conditions
                    </label>
                    
                      <label for="updates" style="display: inline-flex; align-items: center;">
                        <input type="checkbox" id="updates" name="updates" value="yes" style="margin-right: 10px;">
                         I want to subscribe for email updates                    
                         </label>
                    <br>

                    <input type="hidden" name="stock_alerts" value="no">

                    <button type="submit">Submit</button>
                </div>
            </div>
        </div>
    </form>

             <script src="js/reg.js"></script>
    
</body>
</html>
