package PlayerFactory;

import CommonEnum.PlayerSymbol;

import java.util.ArrayList;

public abstract class Player {
    protected PlayerSymbol playerSymbol;
    public Player(PlayerSymbol playerSymbol) {
        this.playerSymbol = playerSymbol;
    }
    public PlayerSymbol getPlayerSymbol() {
        return playerSymbol;
    }
    public abstract ArrayList<Integer> makeMove(int size);
}
