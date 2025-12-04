package PlayerFactory.ConcretePlayer;

import CommonEnum.PlayerSymbol;
import PlayerFactory.Player;

import java.util.ArrayList;
import java.util.Scanner;

public class HumanPlayer extends Player {

    public HumanPlayer(PlayerSymbol playerSymbol) {
        super(playerSymbol);
    }
    @Override
    public ArrayList<Integer> makeMove(int size){
        System.out.println("Please enter the Coordinates You want to make a move:");
        Scanner sc = new Scanner(System.in);
        Integer x = sc.nextInt();
        Integer y = sc.nextInt();
        ArrayList<Integer> moves = new ArrayList<>();
        moves.add(x);
        moves.add(y);
        return moves;
    }
}
