function validateForm(event) {
    let isValid = true;

    // Reset error messages and styling
    const errorMessages = document.querySelectorAll('.error-message');
    errorMessages.forEach(error => {
        error.style.display = 'none'; // Hide all error messages
    });

    const inputs = document.querySelectorAll('input, select');
    inputs.forEach(input => {
        input.classList.remove('invalid');
    });

    // Email validation (regex)
    const email = document.getElementById('email').value;
    const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    if (!emailPattern.test(email)) {
        document.getElementById('email').classList.add('invalid');
        document.getElementById('emailError').style.display = 'block';
        isValid = false;
    }

    // Password validation (at least 8 characters)
    const password = document.getElementById('password').value;
    if (password.length < 8) {
        document.getElementById('password').classList.add('invalid');
        document.getElementById('passwordError').style.display = 'block';
        isValid = false;
    }

    // Confirm password validation (must match password)
    const confirmPassword = document.getElementById('confirmpassword').value;
    if (password !== confirmPassword) {
        document.getElementById('confirmpassword').classList.add('invalid');
        document.getElementById('confirmpasswordError').style.display = 'block';
        isValid = false;
    }

    // Contact number validation (should be exactly 10 digits)
    const contactNumber = document.getElementById('contactno').value;
    const contactPattern = /^\d{10}$/;
    if (!contactPattern.test(contactNumber)) {
        document.getElementById('contactno').classList.add('invalid');
        document.getElementById('contactnoError').style.display = 'block';
        isValid = false;
    }

    // Prevent form submission if validation fails
    if (!isValid) {
        event.preventDefault(); // Stop the form from submitting
    }
}

// Attach the validateForm function to the form's submit event
document.querySelector('form').addEventListener('submit', validateForm);

// Live validation while user is typing
document.getElementById('email').addEventListener('input', function() {
    const email = this.value;
    const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
    if (!emailPattern.test(email)) {
        this.classList.add('invalid');
        document.getElementById('emailError').style.display = 'block';
    } else {
        this.classList.remove('invalid');
        document.getElementById('emailError').style.display = 'none';
    }
});

document.getElementById('password').addEventListener('input', function() {
    const password = this.value;
    if (password.length < 8) {
        this.classList.add('invalid');
        document.getElementById('passwordError').style.display = 'block';
    } else {
        this.classList.remove('invalid');
        document.getElementById('passwordError').style.display = 'none';
    }
});

document.getElementById('confirmpassword').addEventListener('input', function() {
    const password = document.getElementById('password').value;
    const confirmPassword = this.value;
    if (password !== confirmPassword) {
        this.classList.add('invalid');
        document.getElementById('confirmpasswordError').style.display = 'block';
    } else {
        this.classList.remove('invalid');
        document.getElementById('confirmpasswordError').style.display = 'none';
    }
});

document.getElementById('contactno').addEventListener('input', function() {
    const contactNumber = this.value;
    if (!/^\d{10}$/.test(contactNumber)) {
        this.classList.add('invalid');
        document.getElementById('contactnoError').style.display = 'block';
    } else {
        this.classList.remove('invalid');
        document.getElementById('contactnoError').style.display = 'none';
    }
});

   
   document.getElementById('profile_photo').addEventListener('change', function(event) {
       var fileName = event.target.files[0] ? event.target.files[0].name : '';
       var uploadMessage = document.getElementById('uploadMessage');
       
       if (fileName) {
           uploadMessage.textContent = 'File uploaded successfully: ' + fileName;
           uploadMessage.style.color = 'green'; // Green for success
       } else {
           uploadMessage.textContent = '';
       }
   });
