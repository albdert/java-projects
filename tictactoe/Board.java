package tictactoe;

// Board class for å holde informasjon om spillebrett
public class Board {
    private int dim;
    private char[][] board;

    public Board(int dim) {
        this.dim = dim;
        board = new char[dim][dim];

        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public char getCell(int x, int y) {
        return this.board[x][y];
    }

    public boolean moveValid(int x, int y) {
        // sjekk grenser
        if (x>dim || x<0) { return false; }
        if (y>dim || y<0) { return false; }

        // sjekk celle
        if (board[x][y] != 0) { return false; }
        else { return true; }
    }

    public void placeMarker(int x, int y, char id) {
        board[x][y] = id;
    }

    // end-conditions
    public boolean checkWin() {
        // rows && cols
        for (int i=0; i<3; i++) {
            if ((board[i][0]!=0) && (board[i][0] == board[i][1]) && (board[i][1] == board[i][2])) {
                return true;
            }
            if ((board[0][i]!=0) && (board[0][i] == board[1][i]) && (board[1][i] == board[2][i])) {
                return true;
            }
        }

        // diagonal
        if ((board[0][0]!=0) && (board[0][0] == board[1][1]) && (board[1][1] == board[2][2])) {
            return true;
        }
        if ((board[2][0]!=0) && (board[2][0] == board[1][1]) && (board[1][1] == board[0][2])) {
            return true;
        }

        return false;
    }
    
    public boolean checkDraw() {
        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                if (board[i][j] == 0) {
                    return false;
                } 
            }
        }

        return true;
    }

}
