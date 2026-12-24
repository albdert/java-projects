package tictactoe;

import java.util.Scanner;

// Game class for å holde orden på gamestate osv.
public class Game {
    Scanner scanner = new Scanner(System.in);
    Board board = new Board(3);
    UI console = new UI();

    Player player_x = new Player('X');
    Player player_o = new Player('O');

    char turn = player_x.id;

    boolean running = true;

    public void gameLoop() {
        // ------------------------------
        // print start-melding for spill
        // ------------------------------

        while (running) {
            // print spiller tur og board
            console.printNewTurn(turn);
            console.printBoard(board);

            // get input
            int[] move = console.getMove(board, scanner); 
            // check input og plasser marker
            if (!board.moveValid(move[0], move[1])) { continue; };
            board.placeMarker(move[0], move[1], turn);

            // sjekk for win og draw
            if (board.checkWin()) {
                console.printWinner(turn);
                running = false;
                continue;
            }
            if (board.checkDraw()) {
                console.printDraw();
                running = false;
                continue;
            }

            // bytt spiller sin turn
            if (turn == player_x.id) {
                turn = player_o.id;
            }
            if (turn == player_o.id) {
                turn = player_x.id;
            }
        }
    
        scanner.close();
    }
}
