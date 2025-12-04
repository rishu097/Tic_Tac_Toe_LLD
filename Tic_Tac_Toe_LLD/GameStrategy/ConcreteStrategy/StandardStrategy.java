package GameStrategy.ConcreteStrategy;

import CommonEnum.PlayerSymbol;
import Entity.Board;
import GameStrategy.GameStrategy;

public class StandardStrategy implements GameStrategy {

    @Override
    public boolean checkWinner(PlayerSymbol playerSymbol, Board board) {
        int size = board.getSize();

        // Check all rows
        for (int row = 0; row < size; row++) {
            boolean rowWin = true;
            for (int col = 0; col < size; col++) {
                if (board.getCell(row, col).getPlayerSymbol() != playerSymbol) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }
        // Check all columns
        for (int col = 0; col < size; col++) {
            boolean colWin = true;
            for (int row = 0; row < size; row++) {
                if (board.getCell(row, col).getPlayerSymbol() != playerSymbol) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }

        // Check main diagonal (top-left to bottom-right)
        boolean mainDiagWin = true;
        for (int i = 0; i < size; i++) {
            if (board.getCell(i, i).getPlayerSymbol() != playerSymbol) {
                mainDiagWin = false;
                break;
            }
        }
        if (mainDiagWin) return true;

        // Check anti-diagonal (top-right to bottom-left)
        boolean antiDiagWin = true;
        for (int i = 0; i < size; i++) {
            if (board.getCell(i, size - 1 - i).getPlayerSymbol() != playerSymbol) {
                antiDiagWin = false;
                break;
            }
        }
        if (antiDiagWin) return true;

        // No winning condition found
        return false;
    }
    @Override
    public boolean isDraw(Board board) {
        int size = board.getSize();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (board.getCell(row, col).getPlayerSymbol() == null) {
                    return false; // at least one empty cell → NOT a draw
                }
            }
        }

        return true; // all cells occupied
    }

}

