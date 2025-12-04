package PlayerFactory.ConcretePlayer;

import CommonEnum.PlayerSymbol;
import PlayerFactory.Player;

import java.util.ArrayList;
import java.util.Random;

public class AiPlayer extends Player {

    public AiPlayer(PlayerSymbol playerSymbol) {
        super(playerSymbol);
    }
    @Override
    public ArrayList<Integer> makeMove(int size) {
        Random rand = new Random();
        Integer x = rand.nextInt(size);
        Integer y = rand.nextInt(size);
        ArrayList<Integer> moves = new ArrayList<>();
        moves.add(x);
        moves.add(y);
        return moves;
    }
}
