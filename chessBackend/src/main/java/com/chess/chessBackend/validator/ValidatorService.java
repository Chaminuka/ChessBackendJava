package com.chess.chessBackend.validator;

import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Square;
import com.github.bhlangonijr.chesslib.move.Move;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ValidatorService {


    private static final Map<String, Square> squareMap = new HashMap<>();


    private final Map<Integer, Board> games = new HashMap<>();

    static {
        for (Square square : Square.values()) {
            squareMap.put(square.name().toLowerCase(), square);
        }
    }

    public boolean valid(String move, int id) {

        Board board = games.get(id);
        if (board == null) {
            throw new IllegalArgumentException("Game with id " + id + " does not exist");
        }

        if (move.length() != 4) {
            throw new IllegalArgumentException("Move must be in format like e2e4");
        }
        move = move.toLowerCase();

        String fromStr = move.substring(0, 2).toLowerCase(); // "e2"
        String toStr   = move.substring(2, 4).toLowerCase(); // "e4"

        Square from = squareMap.get(fromStr);
        Square to   = squareMap.get(toStr);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Invalid square in move: " + move);
        }

        Move chessMove = new Move(from, to);

        // doMove gibt true zurück, wenn der Zug legal ist und ausgeführt wurde
        return board.doMove(chessMove);
    }



    public void startGame(int id) {
        Board board = new Board();
        games.put(id, board);
    }
}
