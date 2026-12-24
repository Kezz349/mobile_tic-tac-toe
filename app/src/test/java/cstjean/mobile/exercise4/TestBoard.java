package cstjean.mobile.exercise4;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Classe de test pour la plaque de jeu.
 */
public class TestBoard {

    @Test
    public void testCreate() {
        Board board = new Board();

        assertEquals(4, board.getGameBoard().length);
        assertEquals(4, board.getGameBoard()[0].length);
    }

    @Test
    public void testReset() {
        Board emptyBoard = new Board();

        Board fullBoard = new Board();
        for (int row = 0; row < fullBoard.getGameBoard().length; row++) {
            for (int column = 0; column < fullBoard.getGameBoard()[0].length; column++) {
                fullBoard.getGameBoard()[row][column] = 1;
            }
        }

        fullBoard.reset();
        assertArrayEquals(emptyBoard.getGameBoard(), fullBoard.getGameBoard());
    }
}
