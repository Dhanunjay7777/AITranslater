function getUrlParameter(name) {
           name = name.replace(/[\[]/, '\\[').replace(/[\]]/, '\\]');
           var regex = new RegExp('[\\?&]' + name + '=([^&#]*)');
           var results = regex.exec(location.search);
           return results === null ? '' : decodeURIComponent(results[1].replace(/\+/g, ' '));
       }

       document.addEventListener("DOMContentLoaded", function() {
           var errorMessage = getUrlParameter('message');
           const alertBox = document.getElementById('alertBox');
           const alertMessage = document.getElementById('alertMessage');
           const progressBar = alertBox.querySelector('.progress');

           if (errorMessage === 'w3dhsur34s') {
               alertMessage.textContent = 'Password changed successfully!';
               alertBox.classList.add('show', 'success');
           } else if (errorMessage === 'failure') {
               alertMessage.textContent = 'Invalid current password';
               alertBox.classList.add('show', 'error');
           } else if (errorMessage === 'sa456464') {
               alertMessage.textContent = 'Old and New Password Cannot be Same';
               alertBox.classList.add('show', 'error');
           }

           if (alertBox.classList.contains('show')) {
               progressBar.style.transform = 'scaleX(1)';
               setTimeout(() => {
                   alertBox.classList.remove('show', 'success', 'error');
                   progressBar.style.transform = 'scaleX(0)';
               }, 3000);
           }
       });