import CommonEnum.PlayerSymbol;
import CommonEnum.PlayerType;
import GameStrategy.ConcreteStrategy.StandardStrategy;

public class TicTacToeDemo {
    public static void main(String[] args) {
        TicTacToe ticTacToe = new TicTacToe(3,2,new StandardStrategy());
        //Adding a Human and AI player for the Game
        ticTacToe.addPlayer(PlayerSymbol.X, PlayerType.HUMAN);
        ticTacToe.addPlayer(PlayerSymbol.O, PlayerType.AI);

        ticTacToe.Play();
    }
}
