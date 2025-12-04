package ObserverDesign;

import CommonEnum.PlayerSymbol;

import java.util.ArrayList;

public abstract class Subject {
    protected ArrayList<Observer> observers;
    public Subject() {
        observers = new ArrayList<>();
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers(PlayerSymbol symbol,ArrayList<Integer> move) {
        for(Observer o : observers){
            o.update(symbol,move);
        }
    }
}
