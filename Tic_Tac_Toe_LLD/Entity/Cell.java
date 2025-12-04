package Entity;

import CommonEnum.PlayerSymbol;

public class Cell {
    private boolean isOccupied;
    private PlayerSymbol playerSymbol;
    public Cell() {
        isOccupied = false;
        playerSymbol = null;
    }

    public boolean isOccupied() {
        return isOccupied;
    }
    public void occupy(PlayerSymbol symbol){
        isOccupied = true;
        this.playerSymbol = symbol;
    }
    public PlayerSymbol getPlayerSymbol(){
        return this.playerSymbol;
    }


}
