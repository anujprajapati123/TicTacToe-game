🎮 Tic Tac Toe Game

A simple and interactive Tic Tac Toe game built using HTML, CSS, JavaScript, Java, and Spring Boot.

This project demonstrates frontend and backend integration using a REST API and JSON.

🚀 Technologies Used

Frontend

- HTML5
- CSS3
- JavaScript
- Fetch API

Backend

- Java 17
- Spring Boot
- Spring Web
- Maven
- REST API
- JSON

✨ Features

- Interactive Tic Tac Toe game board
- X and O player turns
- Move validation using Java backend
- Winner detection
- Draw detection
- New Game / Restart functionality
- Frontend and backend communication

📁 Project Structure

TicTacToe-Project/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       └── java/
│   │           └── com/tictactoe/
│   │               ├── Main.java
│   │               └── GameController.java
│   └── pom.xml
│
└── frontend/
    ├── index.html
    ├── style.css
    └── script.js

⚙️ How to Run the Project

1. Requirements

- Java JDK 17
- Maven
- Visual Studio Code
- Live Server Extension

2. Start the Backend

Open the project folder in VS Code.

Open the terminal and run:

cd backend
mvn spring-boot:run

The backend will start at:

http://localhost:8080

3. Start the Frontend

- Open the frontend folder.
- Right-click on "index.html".
- Select Open with Live Server.
- The game will open in your browser.

🔗 Backend API

Endpoint:

POST /api/game/move

The frontend sends game moves to the Java backend using JSON.

The backend validates moves and returns the updated game state.

🎯 Project Objective

The main objective of this project is to understand how a web frontend communicates with a Java backend using REST APIs and JSON.

👨‍💻 Developer

Anuj Prajapati

B.Tech Computer Science Engineering

---

⭐ If you like this project, feel free to explore the repository!
