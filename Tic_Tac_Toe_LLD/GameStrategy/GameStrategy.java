package GameStrategy;

import CommonEnum.PlayerSymbol;
import Entity.Board;

public interface GameStrategy {

    boolean checkWinner(PlayerSymbol playerSymbol, Board board);
    boolean isDraw(Board board);
}
