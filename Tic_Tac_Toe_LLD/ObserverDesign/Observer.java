package ObserverDesign;

import CommonEnum.PlayerSymbol;

import java.util.ArrayList;

public interface Observer {
    public void update(PlayerSymbol symbol, ArrayList<Integer> move);
}
