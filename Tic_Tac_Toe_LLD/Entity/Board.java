package Entity;

import CommonEnum.PlayerSymbol;

public class Board {
    private int size;
    private Cell board[][];

    public Board(int size) {
        this.size = size;
        board = new Cell[size][size];
        for(int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {
                board[i][j] = new Cell();
            }
        }
    }

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty(int row, int col) {
        return board[row][col].isOccupied();
    }

    public void makeMove(int row, int col, PlayerSymbol symbol) {
        board[row][col].occupy(symbol);
    }

    public Cell getCell(int row, int col) {
        return board[row][col];
    }

    public void printBoard(Board board) {
        if (board == null) {
            System.out.println("Board is null!");
            return;
        }

        int size = board.getSize();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                PlayerSymbol symbol = board.getCell(row, col).getPlayerSymbol();

                if (symbol == null) {
                    System.out.print("- ");
                } else {
                    System.out.print(symbol + " ");
                }
            }
            System.out.println();
        }
    }


}
