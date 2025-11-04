🧠 Email Assistant Project
✉️ AI-Powered Email Reply Generator

An intelligent Email Assistant that automatically generates professional or casual email replies using Google Gemini API.
This project combines a Spring Boot backend, a React frontend, and a Chrome Extension that integrates directly into Gmail.

🚀 Project Overview
Component	Description
email-writer-sb	Spring Boot backend that connects to the Gemini API to generate replies.
email-writer-frontend	React frontend UI for testing and interacting with the backend.
EMAIL-WRITER-EXT	Chrome extension that injects an AI button directly into Gmail to auto-generate replies.
📂 Folder Structure
EMAIL-ASSISTANT-PROJECT/
│
├── EMAIL-WRITER-EXT/            # Chrome Extension files
│   ├── content.js
│   ├── content.css
│   └── manifest.json
│
├── email-writer-frontend/       # React Frontend
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
├── email-writer-sb/             # Spring Boot Backend
│   ├── src/main/java/com/email/writer/
│   ├── pom.xml
│   └── application.properties
│
└── README.md

⚙️ Setup Instructions
1️⃣ Clone the Repository
git clone https://github.com/YOUR_USERNAME/Email-Assistant-Project.git
cd Email-Assistant-Project

2️⃣ Setup the Backend (Spring Boot)

Navigate to the backend folder:

cd email-writer-sb


Add your Gemini API Key and API URL in application.properties or as environment variables:

server.port=8080
spring.application.name=email-writer-sb
gemini.api.url=https://generativelanguage.googleapis.com
gemini.api.key=YOUR_GEMINI_API_KEY


Run the backend:

mvn spring-boot:run


The backend will start at → http://localhost:8080

3️⃣ Setup the Frontend (React)

Open another terminal and go to:

cd email-writer-frontend


Install dependencies:

npm install


Start the development server:

npm run dev


Runs at → http://localhost:5173

4️⃣ Setup the Chrome Extension

Open Chrome → go to chrome://extensions

Turn on Developer Mode

Click Load unpacked

Select the folder:

EMAIL-WRITER-EXT/


Open Gmail — you’ll see an “AI Reply” button appear in the compose window 🎉

🧩 Tech Stack

Frontend: React (Vite, Material UI)

Backend: Spring Boot (WebFlux, REST)

AI Model: Google Gemini API

Extension: Chrome Manifest v3, Vanilla JS
