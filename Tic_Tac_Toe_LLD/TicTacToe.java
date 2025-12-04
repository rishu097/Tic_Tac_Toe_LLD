import CommonEnum.PlayerSymbol;
import CommonEnum.PlayerType;
import Entity.Board;
import GameStrategy.GameStrategy;
import ObserverDesign.ConcreteObserver.ConsoleObserver;
import ObserverDesign.Observer;
import ObserverDesign.Subject;
import PlayerFactory.*;
import StateDesign.ConcreteState.InProgressState;
import StateDesign.GameContext;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TicTacToe extends Subject {
    private Board board;
    int numberOfPlayers;
    private int boardSize;
    private PlayerFactory playerFactory;
    Queue<Player> players;
    private GameStrategy gameStrategy;
    private GameContext gameContext;


    public TicTacToe(int boardSize,int numberOfPlayers,GameStrategy gameStrategy) {
        this.boardSize = boardSize;
        this.numberOfPlayers = numberOfPlayers;
        this.board = new Board(boardSize);
        this.playerFactory = new PlayerFactory();
        this.gameStrategy = gameStrategy;
        this.players = new LinkedList<Player>();
        this.gameContext = new GameContext();
        this.observers = new ArrayList<Observer>();
        this.observers.add(new ConsoleObserver());
    }
    public void addPlayer(PlayerSymbol playerSymbol, PlayerType playerType){
        Player player = playerFactory.CreatePlayer(playerSymbol, playerType);
        players.add(player);

    }

    public void Play(){
        board.printBoard(this.board);
        while(gameContext.getGameState() instanceof InProgressState){

            Player playingPlayer = players.peek();
            assert playingPlayer != null;
            ArrayList<Integer> moves = playingPlayer.makeMove(boardSize);
            if(board.isEmpty(moves.get(0),moves.get(1))){
                System.out.println("The Cell is Occupied Please Select a Different Position");
                continue;
            }
            else{
                board.makeMove(moves.get(0),moves.get(1),playingPlayer.getPlayerSymbol());
                notifyObservers(playingPlayer.getPlayerSymbol(),moves);
                if(gameStrategy.checkWinner(playingPlayer.getPlayerSymbol(),board)){
                    gameContext.setNextState(false);

                    System.out.println(playingPlayer.getPlayerSymbol() + " has Won the Game");
                }
            }

            if(gameStrategy.isDraw(board)){
                gameContext.setNextState(true);
                System.out.println("The Game was a Draw");
            }
            players.poll();
            players.add(playingPlayer);
            board.printBoard(this.board);
        }
    }

}
