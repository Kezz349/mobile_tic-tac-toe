package cstjean.mobile.exercise4;

/**
 * Classe board pour la logique de la planche de jeu.
 */
public class Board {

    /**
     * Planche du jeu qui représente chaque case.
     * 0 = vide, 1 = premier joueur, 2 = deuxième joueur
     */
    private final int[][] board = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
    };

    public int[][] getGameBoard() {
        return board;
    }

    /**
     * Methode pour réinitialiser la planche de jeu.
     */
    public void reset() {
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[0].length; column++) {
                board[row][column] = 0;
            }
        }
    }
}
