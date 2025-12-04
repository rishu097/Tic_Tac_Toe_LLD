package StateDesign.ConcreteState;

import StateDesign.GameContext;
import StateDesign.GameState;

public class WinState implements GameState {
    @Override
    public void setNextState(GameContext gameContext, boolean Draw) {
        gameContext.setState(new InProgressState());
    }
}
