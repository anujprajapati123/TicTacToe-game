const API_URL = "http://localhost:8080/api/game/move";

let board = [
    ["", "", ""],
    ["", "", ""],
    ["", "", ""]
];

let currentPlayer = "X";
let gameOver = false;
let xScore = 0;
let oScore = 0;
let drawScore = 0;

const cells = document.querySelectorAll(".cell");
const statusLabel = document.getElementById("status");
const errorLabel = document.getElementById("errorMessage");

function setBoardDisabled(disabled) {
    cells.forEach(cell => {
        const row = Number(cell.dataset.row);
        const col = Number(cell.dataset.col);
        cell.disabled = disabled || board[row][col] !== "";
    });
}

function updateBoard() {
    cells.forEach(cell => {
        const row = Number(cell.dataset.row);
        const col = Number(cell.dataset.col);
        const value = board[row][col];

        cell.textContent = value;
        cell.classList.remove("x", "o");

        if (value === "X") cell.classList.add("x");
        if (value === "O") cell.classList.add("o");

        cell.disabled = gameOver || value !== "";
    });
}

function updateScore() {
    document.getElementById("xScore").textContent = xScore;
    document.getElementById("oScore").textContent = oScore;
    document.getElementById("drawScore").textContent = drawScore;
}

async function makeMove(row, col) {
    if (gameOver || board[row][col] !== "") return;

    errorLabel.textContent = "";
    setBoardDisabled(true);

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                board: board,
                row: row,
                col: col,
                currentPlayer: currentPlayer
            })
        });

        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.message || "Invalid move");
        }

        board = data.board;
        currentPlayer = data.currentPlayer;

        if (data.status === "WIN") {
            gameOver = true;
            if (data.winner === "X") xScore++;
            else oScore++;
            statusLabel.textContent = data.message;
        } else if (data.status === "DRAW") {
            gameOver = true;
            drawScore++;
            statusLabel.textContent = data.message;
        } else {
            statusLabel.textContent = data.message;
        }

        updateBoard();
        updateScore();
    } catch (error) {
        errorLabel.textContent =
            "Backend connection error: " + error.message;
        setBoardDisabled(false);
    }
}

cells.forEach(cell => {
    cell.addEventListener("click", () => {
        makeMove(
            Number(cell.dataset.row),
            Number(cell.dataset.col)
        );
    });
});

function newGame() {
    board = [
        ["", "", ""],
        ["", "", ""],
        ["", "", ""]
    ];
    currentPlayer = "X";
    gameOver = false;
    statusLabel.textContent = "Player X's Turn";
    errorLabel.textContent = "";
    updateBoard();
}

function resetScore() {
    xScore = 0;
    oScore = 0;
    drawScore = 0;
    updateScore();
    newGame();
}

document.getElementById("newGame")
    .addEventListener("click", newGame);

document.getElementById("resetScore")
    .addEventListener("click", resetScore);

updateBoard();
updateScore();
