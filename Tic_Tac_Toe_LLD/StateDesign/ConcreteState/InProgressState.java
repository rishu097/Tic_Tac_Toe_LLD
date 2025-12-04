package StateDesign.ConcreteState;

import StateDesign.GameContext;
import StateDesign.GameState;

public class InProgressState implements GameState {

    @Override
    public void setNextState(GameContext gameContext, boolean Draw) {
        if(Draw) {
            gameContext.setState(new DrawState());
        }
        else{
            gameContext.setState(new WinState());
        }
    }
}
