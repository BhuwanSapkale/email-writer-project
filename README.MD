# Email Writer Assistant ✉️

This is an AI-powered email reply generator Chrome extension integrated with:
- React Frontend (Vite + MUI)
- Spring Boot Backend (Gemini API)
- Chrome Extension for Gmail Integration

## Structure
EMAIL-ASSISTANT-PROJECT/
┣ EMAIL-WRITER-EXT/ # Chrome extension
┣ email-writer-frontend/ # React frontend
┗ email-writer-sb/ # Spring Boot backend

bash
Copy code

## How to Run

### Backend
```bash
cd email-writer-sb
./mvnw spring-boot:run
Frontend
bash
Copy code
cd email-writer-frontend
npm install
npm run dev
Extension
Go to chrome://extensions

Enable Developer Mode

Click Load unpacked and select EMAIL-WRITER-EXT/

sql
Copy code

Then push again:
```bash
git add README.md
git commit -m "Added README"
git push
✅ Step 6: Verify
Go to your repo → you’ll see all three folders:

Copy code
EMAIL-WRITER-EXT/
email-writer-frontend/
email-writer-sb/