package PlayerFactory;

import CommonEnum.PlayerSymbol;
import CommonEnum.PlayerType;
import PlayerFactory.ConcretePlayer.AiPlayer;
import PlayerFactory.ConcretePlayer.HumanPlayer;

public class PlayerFactory {
    public PlayerFactory(){};
    public Player CreatePlayer(PlayerSymbol playerSymbol, PlayerType playerType) {
        switch (playerType) {
            case HUMAN:
                return new HumanPlayer(playerSymbol);
            case AI:
                return new AiPlayer(playerSymbol);
            default:
                throw new IllegalArgumentException("Invalid player type");
        }
    }
}
