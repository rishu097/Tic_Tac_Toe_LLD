package ObserverDesign.ConcreteObserver;

import CommonEnum.PlayerSymbol;
import ObserverDesign.Observer;

import java.util.ArrayList;

public class ConsoleObserver implements Observer {

    @Override
    public void update(PlayerSymbol playerSymbol, ArrayList<Integer> move){
        System.out.println("Player Symbol: " + playerSymbol + " placed at ("+move.getFirst()+","+move.getLast()+")");
    }
}
