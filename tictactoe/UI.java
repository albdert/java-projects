package tictactoe;

import java.util.Scanner;

// grafikk (concole eller GUI-basert)
public class UI {

    public UI() {
        System.out.println("______________________");
        System.out.println("|                    |");
        System.out.println("|     TicTacToe      |");
        System.out.println("|____________________|");
    }

    public void printNewTurn(char playerID) {
        System.out.printf("\n\n");
        System.out.println("____________________");
        System.out.printf("  Player %c's turn  \n", playerID);
        System.out.println("____________________");
    }

    public void printBoard(Board board) {
        System.out.printf("\n     |     |     \n");
        System.out.printf("  %c  |  %c  |  %c  \n", board.getCell(0, 0), board.getCell(0, 1), board.getCell(0, 2));
        System.out.printf("_____|_____|_____\n");
        System.out.printf("     |     |     \n");
        System.out.printf("  %c  |  %c  |  %c  \n", board.getCell(1, 0), board.getCell(1, 1), board.getCell(1, 2));
        System.out.printf("_____|_____|_____\n");
        System.out.printf("     |     |     \n");
        System.out.printf("  %c  |  %c  |  %c  \n", board.getCell(2, 0), board.getCell(2, 1), board.getCell(2, 2));
        System.out.printf("_____|_____|_____\n");
    }

    public void printWinner(char playerID) {
        System.out.printf("\n\n");
        System.out.println("____________________");
        System.out.printf("  Player %c's wins! \n", playerID);
        System.out.println("____________________");
    }

    public void printDraw() {
        System.out.printf("\n\n");
        System.out.println("____________________");
        System.out.printf("       Draw         \n");
        System.out.println("____________________");
    }

    public int[] getMove(Board board, Scanner scanner) {

        String input = "";
        int[] move = new int[2];

        boolean valid = false;
        
        while (!valid) {
            move = new int[2];

            System.out.println("Skriv inn ønsket trekk [x,y]:");
            System.out.print(">");

            // input fra bruker

            //Scanner scanner = new Scanner(System.in);
            input = scanner.nextLine();
            // frigjør scanner-ressursen
            //scanner.close();
            /* 
            try {
                Scanner scanner = new Scanner(System.in);
                input = scanner.nextLine();
                // frigjør scanner-ressursen
                scanner.close();
            } catch (Exception e) {
                System.out.println("Skriv inn et gyldig felt...");
                continue;
            }*/

            // splitt input og lagre verdi for x og y separert
            String[] axes = input.split(",");
            if (axes.length!=2) { 
                System.out.println("Trekket må ha to felter på formen: x,y ...");
                continue; 
            }

            // endre fra string til integer type
            try {
                move[0] = Integer.parseInt(axes[0]);
                move[1] = Integer.parseInt(axes[1]);
                valid = true;

            } catch (Exception e) {
                System.out.println("Trekket må inneholde to gyldige felter ...");
                continue;
            }
        }

        System.out.println("\n\ntest\n\n");

        return move;
    }

        //System.out.println(" -------------------- ");
        //System.out.println("   player X's turn    ");
    
}
