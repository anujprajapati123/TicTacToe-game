package com.tictactoe;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class GameController {

    @PostMapping("/move")
    public ResponseEntity<?> makeMove(@RequestBody MoveRequest request) {
        List<List<String>> board = request.board;

        if (board == null || board.size() != 3) {
            return badRequest("Invalid board");
        }

        for (List<String> row : board) {
            if (row == null || row.size() != 3) {
                return badRequest("Invalid board");
            }
            for (String cell : row) {
                if (cell == null ||
                    !(cell.equals("") || cell.equals("X") || cell.equals("O"))) {
                    return badRequest("Invalid cell");
                }
            }
        }

        if (!"X".equals(request.currentPlayer) &&
            !"O".equals(request.currentPlayer)) {
            return badRequest("Invalid player");
        }

        int r = request.row;
        int c = request.col;

        if (r < 0 || r > 2 || c < 0 || c > 2) {
            return badRequest("Invalid position");
        }

        if (checkWinner(board) != null || isDraw(board)) {
            return badRequest("Game already finished");
        }

        if (!board.get(r).get(c).equals("")) {
            return badRequest("Position already occupied");
        }

        board.get(r).set(c, request.currentPlayer);

        String winner = checkWinner(board);
        if (winner != null) {
            return ResponseEntity.ok(new GameResponse(
                board, "WIN", winner, request.currentPlayer,
                "Player " + winner + " Wins!"
            ));
        }

        if (isDraw(board)) {
            return ResponseEntity.ok(new GameResponse(
                board, "DRAW", "", request.currentPlayer, "Match Draw!"
            ));
        }

        String nextPlayer = request.currentPlayer.equals("X") ? "O" : "X";

        return ResponseEntity.ok(new GameResponse(
            board, "CONTINUE", "", nextPlayer,
            "Player " + nextPlayer + "'s Turn"
        ));
    }

    private ResponseEntity<Map<String, String>> badRequest(String message) {
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }

    private String checkWinner(List<List<String>> b) {
        for (int i = 0; i < 3; i++) {
            if (!b.get(i).get(0).isEmpty()
                && b.get(i).get(0).equals(b.get(i).get(1))
                && b.get(i).get(1).equals(b.get(i).get(2))) {
                return b.get(i).get(0);
            }
        }

        for (int j = 0; j < 3; j++) {
            if (!b.get(0).get(j).isEmpty()
                && b.get(0).get(j).equals(b.get(1).get(j))
                && b.get(1).get(j).equals(b.get(2).get(j))) {
                return b.get(0).get(j);
            }
        }

        if (!b.get(0).get(0).isEmpty()
            && b.get(0).get(0).equals(b.get(1).get(1))
            && b.get(1).get(1).equals(b.get(2).get(2))) {
            return b.get(0).get(0);
        }

        if (!b.get(0).get(2).isEmpty()
            && b.get(0).get(2).equals(b.get(1).get(1))
            && b.get(1).get(1).equals(b.get(2).get(0))) {
            return b.get(0).get(2);
        }

        return null;
    }

    private boolean isDraw(List<List<String>> board) {
        for (List<String> row : board) {
            for (String cell : row) {
                if (cell.isEmpty()) return false;
            }
        }
        return true;
    }

    public static class MoveRequest {
        public List<List<String>> board;
        public int row;
        public int col;
        public String currentPlayer;
    }

    public static class GameResponse {
        public List<List<String>> board;
        public String status;
        public String winner;
        public String currentPlayer;
        public String message;

        public GameResponse(List<List<String>> board, String status,
                            String winner, String currentPlayer, String message) {
            this.board = board;
            this.status = status;
            this.winner = winner;
            this.currentPlayer = currentPlayer;
            this.message = message;
        }
    }
}
