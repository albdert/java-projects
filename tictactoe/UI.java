package tictactoe;

import java.util.InputMismatchException;
import java.util.Scanner;

// grafikk (concole eller GUI-basert)
public class UI {

    public UI() {
        System.out.println("______________________");
        System.out.println("|                    |");
        System.out.println("|     TicTacToe      |");
        System.out.println("|____________________|");
    }

    public int[] getMove(Board board) {
        Scanner scanner = new Scanner(System.in);

        String input = "";
        int[] move = new int[2];

        boolean valid = false;
        
        while (!valid) {
            System.out.println("Skriv inn ønsket trekk [x,y]:");
            System.out.print(">");

            try {
                input = scanner.nextLine();
                valid = true;
            } catch (Exception e) {
                System.out.println("Skriv inn et gyldig felt...");
            }

            String[] axes = input.split(",");
            if (axes.length!=2) { 
                System.out.println("Trekket må ha to felter på formen: x,y ...");
                continue; 
            }

            try {
                move[0] = Integer.parseInt(axes[0]);
                move[1] = Integer.parseInt(axes[1]);
            } catch (Exception e) {
                System.out.println("Trekket må inneholde to gyldige felter ...");
                continue;
            }
    
        }
        
        // frigjør scanner-ressursen
        scanner.close();
    }

        //System.out.println(" -------------------- ");
        //System.out.println("   player X's turn    ");
    
}
