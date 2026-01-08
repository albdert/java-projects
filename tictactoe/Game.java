package tictactoe;

// Game class for å holde orden på gamestate osv.
public class Game {
    Board board = new Board(3);
    UI console = new UI();

    Player player_x = new Player('X');
    Player player_o = new Player('O');

    char turn = player_x.id;

    boolean running = true;

    public void gameLoop() {
        while (running) {
            int[] move = console.getMove(board); 
            board.placeMarker(move[0], move[1], turn);

        }
    }
}
