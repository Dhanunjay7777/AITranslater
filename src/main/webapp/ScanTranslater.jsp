<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="consumernav.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Scan From Device</title>
    <link rel="stylesheet" href="css/Scan.css"/>
   
</head>
<body>
    <h2>Image To Text</h2>

    <div class="drop-area" id="dropArea">
        <p>Drag & drop an image here or <input type="file" id="fileInput" accept="image/*"></p>
    </div>
    <div class="preview-container">
        <img id="imagePreview" class="image-preview" alt="Uploaded Image">
    </div>

<div id="extractedTextContainer">
    <div id="extractedText" contenteditable="true"></div>
    <button id="copyBtn" class="copy-btn" onclick="copyText()">📋 Copy</button>
</div>

<script>
const dropArea = document.getElementById('dropArea');
const fileInput = document.getElementById('fileInput');
const imagePreview = document.getElementById('imagePreview');
const extractedTextDiv = document.getElementById('extractedText');
const extractedTextContainer = document.getElementById('extractedTextContainer');
const loader = document.createElement('div'); // Loader element
loader.className = 'loader';
document.body.appendChild(loader); // Append loader

// Prevent default behaviors for drag & drop
['dragenter', 'dragover', 'dragleave', 'drop'].forEach(eventName => {
    dropArea.addEventListener(eventName, preventDefaults, false);
});

function preventDefaults(e) {
    e.preventDefault();
    e.stopPropagation();
}

// Highlight drop area when dragging over
['dragenter', 'dragover'].forEach(eventName => {
    dropArea.addEventListener(eventName, () => dropArea.classList.add('highlight'), false);
});

// Remove highlight when dragging leaves
['dragleave', 'drop'].forEach(eventName => {
    dropArea.addEventListener(eventName, () => dropArea.classList.remove('highlight'), false);
});

// Handle dropped files
dropArea.addEventListener('drop', handleDrop, false);

function handleDrop(e) {
    const dt = e.dataTransfer;
    const files = dt.files;
    if (files.length > 0) {
        processFile(files[0]);
    }
}

// Handle file input change
fileInput.addEventListener('change', function(event) {
    const file = event.target.files[0];
    if (file) {
        processFile(file);
    }
});

function processFile(file) {
    const reader = new FileReader();
    reader.onload = function(e) {
        imagePreview.src = e.target.result;
        imagePreview.style.display = 'block';
    };
    reader.readAsDataURL(file);

    // Show loader while analyzing
    loader.style.display = 'block';
    extractedTextContainer.style.display = 'none';

    uploadImage(file);
}

function uploadImage(file) {
    const formData = new FormData();
    formData.append("file", file);

    fetch("/consumer/upload", {
        method: "POST",
        body: formData
    })
    .then(response => response.text())
    .then(data => {
        loader.style.display = 'none'; // Hide loader
        extractedTextDiv.innerText = data;
        extractedTextContainer.style.display = "block";
    })
    .catch(error => {
        console.error("Error:", error);
        loader.style.display = 'none'; // Hide loader
    });
}

function copyText() {
    const text = extractedTextDiv.innerText;
    navigator.clipboard.writeText(text).then(() => {
        alert("Text copied!");
    });
}
</script>


</body>
</html>
