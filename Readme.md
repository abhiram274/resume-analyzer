# 📄 Resume Analyzer using Spring Boot & Gemini AI

An AI-powered Resume Analyzer that extracts text from PDF resumes, analyzes the candidate's skills using Google's Gemini AI, and provides:

- ✅ Skills Found
- ⚠ Missing Skills
- 💡 Improvement Suggestions

This project demonstrates the integration of Generative AI with Spring Boot and PDF processing to build a real-world AI application.

---

# 🚀 Features

- Upload Resume (PDF)
- Extract text using Apache PDFBox
- Analyze resume using Gemini AI
- Detect technical skills
- Identify missing industry-relevant skills
- Suggest improvements
- Responsive HTML/CSS/JavaScript frontend
- REST API built with Spring Boot

---

# 🛠 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Web
- Spring WebFlux (WebClient)
- Apache PDFBox
- Jackson
- Lombok

### AI
- Google Gemini 2.5 Flash Lite API

### Frontend
- HTML5
- CSS3
- JavaScript

---

# 📁 Project Structure

```
resume-analyzer
│
├── controller
│      ResumeController.java
│
├── service
│      PdfService.java
│      AiService.java
│
├── dto
│      AnalysisResponse.java
│
├── config
│      GeminiConfig.java
│
├── exception
│      GlobalExceptionHandler.java
│
├── resources
│      application.properties
│
└── static
       index.html
       style.css
       script.js
```

---

# ⚙️ Installation

## 1. Clone Repository

```bash
git clone https://github.com/your-username/resume-analyzer.git
```

---

## 2. Open Project

Open using:

- VS Code
- IntelliJ IDEA
- Eclipse

---

## 3. Configure Gemini API Key

Inside

```
src/main/resources/application.properties
```

Add

```properties
gemini.api.key=YOUR_GEMINI_API_KEY
```

Get your API key from:

https://aistudio.google.com/

---

## 4. Install Dependencies

```bash
mvn clean install
```

---

## 5. Run Project

```bash
mvn spring-boot:run
```

Application runs on

```
http://localhost:8080
```

---

# 📥 API Endpoint

## Analyze Resume

```
POST /resume/analyze
```

Request Type

```
multipart/form-data
```

Parameter

| Name | Type |
|------|------|
| file | PDF |

---

# 📤 Sample Response

```json
{
  "skillsFound": [
    "Java",
    "Spring Boot",
    "REST API",
    "MySQL"
  ],
  "missingSkills": [
    "Docker",
    "AWS",
    "Kubernetes"
  ],
  "suggestions": [
    "Learn Docker",
    "Build Cloud Projects",
    "Include measurable achievements"
  ]
}
```

---

# 🔄 Workflow

```
Upload Resume PDF
        │
        ▼
Apache PDFBox
Extract Resume Text
        │
        ▼
Gemini AI API
Resume Analysis
        │
        ▼
Spring Boot
Convert JSON
        │
        ▼
Frontend
Display Skills & Suggestions
```

---

# 📸 Screenshots

## Home Page

> Add screenshot here

---

## Analysis Result

> Add screenshot here

---

# 📚 Concepts Used

- REST API Development
- File Upload
- Multipart Requests
- PDF Parsing
- Prompt Engineering
- JSON Parsing
- DTO Mapping
- Exception Handling
- AI Integration
- Client-Server Architecture

---

# 💡 Future Enhancements

- ATS Resume Score (0-100)
- Resume vs Job Description Matching
- Resume Summary Generator
- Resume Rewriter using AI
- Authentication & User Accounts
- Resume History
- Dashboard
- Download Analysis Report (PDF)
- Multi-language Resume Support

---

# 🎯 Learning Outcomes

Through this project, I learned:

- Building REST APIs using Spring Boot
- Handling file uploads in Java
- Extracting PDF content using Apache PDFBox
- Integrating Google Gemini AI
- Designing effective AI prompts
- Parsing AI-generated JSON into Java DTOs
- Building a responsive frontend using HTML, CSS, and JavaScript
- Exception handling and clean architecture

---

# 👨‍💻 Author

**Your Name**

B.Tech CSE Student

Interested in

- Artificial Intelligence
- Full Stack Development
- Spring Boot
- Generative AI

---

# ⭐ If you found this project helpful

Please consider giving it a ⭐ on GitHub!