function triggerFileInput() {
         document.getElementById('fileInput').click();
     }

     function handleFileChange(event) {
         var file = event.target.files[0];
         if (file) {
             var reader = new FileReader();
             reader.onload = function(e) {
                 document.getElementById('profileImage').src = e.target.result;
             };
             reader.readAsDataURL(file);

             // Submit the form to upload the image
             document.getElementById('profileImageForm').submit();
         }
     }