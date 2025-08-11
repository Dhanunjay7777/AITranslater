<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>AI Translator</title>
    <link rel="stylesheet" type="text/css" href="./css/translater.css">
</head>
<body>

<%@ include file="consumernav.jsp" %>
 
    <div class="translator-container">
        <h2 class="translator-title">AI Translator</h2>

        <form id="translatorForm">
            <textarea class="translator-textarea" name="text" placeholder="Enter text"></textarea>

            <div class="translator-select-container">
                <select class="translator-select" name="srcLang">
                    <option value="">Select Source Language</option>
                    <option value="en">English</option>
                    <option value="te">Telugu</option>
                    <option value="hi">Hindi</option>
                    <option value="ta">Tamil</option>
                    <option value="kn">Kannada</option>
                    <option value="ml">Malayalam</option>
                    <option value="mr">Marathi</option>
                    <option value="bn">Bengali</option>
                    <option value="gu">Gujarati</option>
                    <option value="ur">Urdu</option>
                    <option value="pa">Punjabi</option>
                    <option value="or">Odia</option>
                    <option value="as">Assamese</option>
                    <option value="ne">Nepali</option>
                    <option value="si">Sinhala</option>
                    <option value="fr">French</option>
                    <option value="es">Spanish</option>
                    <option value="de">German</option>
                    <option value="ru">Russian</option>
                    <option value="zh-CN">Chinese (Simplified)</option>
                    <option value="ja">Japanese</option>
                    <option value="ko">Korean</option>
                    <option value="ar">Arabic</option>
                    <option value="it">Italian</option>
                </select>

                <select class="translator-select" name="destLang">
                    <option value="">Select Destination Language</option>
                    <option value="te">Telugu</option>
                    <option value="en">English</option>
                    <option value="hi">Hindi</option>
                    <option value="ta">Tamil</option>
                    <option value="kn">Kannada</option>
                    <option value="ml">Malayalam</option>
                    <option value="mr">Marathi</option>
                    <option value="bn">Bengali</option>
                    <option value="gu">Gujarati</option>
                    <option value="ur">Urdu</option>
                    <option value="pa">Punjabi</option>
                    <option value="or">Odia</option>
                    <option value="as">Assamese</option>
                    <option value="ne">Nepali</option>
                    <option value="si">Sinhala</option>
                    <option value="fr">French</option>
                    <option value="es">Spanish</option>
                    <option value="de">German</option>
                    <option value="ru">Russian</option>
                    <option value="zh-CN">Chinese (Simplified)</option>
                    <option value="ja">Japanese</option>
                    <option value="ko">Korean</option>
                    <option value="ar">Arabic</option>
                    <option value="it">Italian</option>
                </select>
            </div>

            <button class="translator-button" type="submit">Translate</button>
        </form>

        <h3 class="translator-result">Translated Text: <span id="translatedText"></span></h3>
    </div>

<script>
document.getElementById("translatorForm").onsubmit = async function(event) {
    event.preventDefault(); // Prevent default form submission

    let text = document.querySelector("textarea[name='text']").value;
    let srcLang = document.querySelector("select[name='srcLang']").value;
    let destLang = document.querySelector("select[name='destLang']").value;

    let requestData = {
        text: text,
        srcLang: srcLang,
        destLang: destLang
    };

    try {
        let response = await fetch("/consumer/translate", {
            method: "POST",
            headers: {
                "Content-Type": "application/json" 
            },
            body: JSON.stringify(requestData) 
        });

        let data = await response.json();
        console.log("Server Response:", data); // Debugging
        document.getElementById("translatedText").innerText = data.translated_text || "Translation error";
    } catch (error) {
        console.error("Translation Error:", error);
        document.getElementById("translatedText").innerText = "Error in translation";
    }
};
</script>


</body>
</html>
