package StateDesign;

import PlayerFactory.Player;
import StateDesign.ConcreteState.InProgressState;

public class GameContext {
    private GameState gameState;
    public GameContext() {
        gameState = new InProgressState();
    }
    public void setState(GameState gameState) {
        this.gameState = gameState;
    }
    public GameState getGameState() {
        return gameState;
    }
    public void setNextState(boolean draw) {
        this.gameState.setNextState(this,draw);
    }
}
