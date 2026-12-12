# BillWise AI — Smart UPI & Receipt Expense Splitter

BillWise AI automatically parses raw Indian UPI SMS alerts and receipt text into structured expenses, splits bills across group members, tracks net balances, and visualizes category-wise spending.

## Tech Stack
- **Frontend:** HTML5, CSS3, Vanilla JavaScript, Chart.js
- **Core Backend:** Java, Spring Boot, Spring Data JPA, H2 Database (`RestClient` microservice orchestration)
- **AI & Analytics Microservice:** Python, FastAPI, Pandas, Regex NLP Parser

## Architecture
`Frontend (HTML/JS)` -> `Java Spring Boot (Port 8080 + H2 DB)` -> `Python FastAPI AI Service (Port 8000)`

## How to Run Locally

### 1. Start the Python AI Service (Port 8000)

    cd ai-python
    pip install fastapi uvicorn pandas
    uvicorn main:app --reload --port 8000

### 2. Start the Java Spring Boot Backend (Port 8080)

    cd backend-java
    ./mvnw spring-boot:run

### 3. Open the Frontend
Open `frontend/index.html` in any browser, paste a UPI SMS (e.g., `Paid Rs. 1250 to Swiggy via UPI on 12-Dec`), and click **Parse via AI & Save to Backend**.

## Team
- Piyush
- Harsha
- Prasanna
- Nivas
- Preetham
