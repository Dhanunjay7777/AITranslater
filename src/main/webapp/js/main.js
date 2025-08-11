// Function to get URL parameters (unchanged)
function getUrlParameter(name) {
    name = name.replace(/[\[]/, '\\[').replace(/[\]]/, '\\]');
    var regex = new RegExp('[\\?&]' + name + '=([^&#]*)');
    var results = regex.exec(location.search);
    return results === null ? '' : decodeURIComponent(results[1].replace(/\+/g, ' '));
}

const alertBox = document.getElementById('alertBox');
const alertMessage = document.getElementById('alertMessage');
const progressBar = alertBox ? alertBox.querySelector('.progress') : null;

if (alertBox && alertMessage) {
    var errorMessage = getUrlParameter('error');
    var message = getUrlParameter('msg');

    if (errorMessage === 'invalid') {
        alertMessage.textContent = 'Invalid credentials';
    } else if (errorMessage === 'exist') {
        alertMessage.textContent = 'Email Already Exists';
    } else if (message === 'success') {
        alertMessage.textContent = 'Registration Successful';
    } 
    
    if (errorMessage || message) {
        alertBox.style.display = 'block';
        alertBox.classList.add('show');
        if (progressBar) {
            progressBar.style.transform = 'scaleX(1)';
        }
        setTimeout(() => {
            alertBox.classList.remove('show');
            alertBox.style.display = 'none';
            if (progressBar) {
                progressBar.style.transform = 'scaleX(0)';
            }
        }, 3000);
    }
}

// Cache profile image
function cacheProfileImage(url) {
    const cachedImage = localStorage.getItem('profileImage');
    if (!cachedImage) {
        fetch(url)
            .then(res => res.blob())
            .then(blob => {
                const reader = new FileReader();
                reader.onloadend = () => localStorage.setItem('profileImage', reader.result);
                reader.readAsDataURL(blob);
            })
            .catch(() => console.warn("Failed to cache profile image"));
    }
    return cachedImage || url;
}

// Google OAuth Login Handler
window.handleCredentialResponse = function(response) {
    console.log("Google ID Token:", response.credential);
    fetch('http://localhost:8080/google-login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ token: response.credential })
    })
    .then(res => {
        if (!res.ok) throw new Error('Google login endpoint failed: ' + res.status);
        return res.json();
    })
    .then(data => {
        if (data.success) {
            window.location.href = "/myhome";
        } else {
            alert("Google Login Failed");
        }
    })
    .catch(error => console.warn("Google Login Error:", error));
};

// Fetch and Display User Info
document.addEventListener("DOMContentLoaded", function() {
    const userInfo = document.getElementById("user-info");
    if (userInfo) {
        fetch('http://localhost:8080/google-login/session')
            .then(res => res.json())
            .then(data => {
                if (data.loggedIn) {
                    const profileImage = cacheProfileImage(data.picture);
                    userInfo.innerHTML = `
                        <img src="${profileImage}" alt="Profile" width="50" onerror="this.src='https://via.placeholder.com/50'; this.onerror=null;">
                        <p>Welcome, ${data.name}!</p>
                        <button id="logoutBtn">Logout</button>
                    `;
                    const logoutBtn = document.getElementById("logoutBtn");
                    if (logoutBtn) {
                        logoutBtn.addEventListener("click", function() {
                            fetch('http://localhost:8080/google-login/logout', { method: 'POST' })
                                .then(() => {
                                    window.location.href = "/";
                                });
                        });
                    }
                }
            })
            .catch(error => console.error("Error fetching session:", error));
    }
});