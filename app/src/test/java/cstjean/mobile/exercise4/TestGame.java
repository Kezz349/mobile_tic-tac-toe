package cstjean.mobile.exercise4;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Classe pour les tests de la logique interne du jeu.
 */
public class TestGame {
    @Test
    public void testCreate() {
        Game game = new Game();

        assertEquals(1, game.getPlayer1().getTag());
        assertEquals(2, game.getPlayer2().getTag());
        assertNotNull(game.getBoard());
    }

    @Test
    public void testGetPlayer1() {
        Game game = new Game();

        assertEquals(1, game.getPlayer1().getTag());
    }

    @Test
    public void testGetPlayer2() {
        Game game = new Game();

        assertEquals(2, game.getPlayer2().getTag());
    }

    @Test
    public void testGetBoard() {
        Game game = new Game();
        Board board = game.getBoard();

        assertNotNull(board);
        assertSame(board, game.getBoard());
    }

    @Test
    public void testNextTurn() {
        Game game = new Game();

        game.nextTurn();

        assertEquals(2, game.getPlayerTurn());
    }

    @Test
    public void testResetGame() {
        Game game = new Game();

        game.getBoard().getGameBoard()[0][0] = 1;
        game.getBoard().getGameBoard()[2][2] = 2;
        game.getPlayer1().setScore(5);
        game.getPlayer2().setScore(8);
        game.nextTurn();

        game.resetGame();

        assertEquals(1, game.getPlayerTurn());
        assertEquals(0, game.getPlayer1().getScore());
        assertEquals(0, game.getPlayer2().getScore());

        for (int row = 0; row < game.getBoard().getGameBoard().length; row++) {
            for (int column = 0; column < game.getBoard().getGameBoard()[0].length; column++) {
                assertEquals(0, game.getBoard().getGameBoard()[row][column]);
            }
        }
    }

    @Test
    public void testCalculatePointsAndUpdate() {
        Game game = new Game();
        int[][] board = game.getBoard().getGameBoard();

        board[0][0] = 1;
        board[0][1] = 1;
        board[0][2] = 1;

        board[0][3] = 2;
        board[1][3] = 2;
        board[2][3] = 2;
        board[3][3] = 2;

        game.updatePoints();
        assertEquals(1, game.getPlayer1().getScore());
        assertEquals(3, game.getPlayer2().getScore());

        Game game2 = new Game();
        int[][] board2 = game2.getBoard().getGameBoard();

        board2[2][0] = 1;
        board2[1][1] = 1;
        board2[0][2] = 1;

        board2[3][1] = 2;
        board2[2][2] = 2;
        board2[1][3] = 2;

        game2.updatePoints();
        assertEquals(1, game2.getPlayer1().getScore());
        assertEquals(1, game2.getPlayer2().getScore());

        Game game3 = new Game();
        int[][] board3 = game3.getBoard().getGameBoard();

        board3[0][0] = 1;
        board3[0][1] = 1;
        board3[0][2] = 1;
        board3[0][3] = 1;

        game3.updatePoints();
        assertEquals(3, game3.getPlayer1().getScore());

        board3[0][0] = 2;
        board3[1][1] = 2;
        board3[2][2] = 2;
        board3[3][3] = 2;

        game3.updatePoints();
        assertEquals(3, game3.getPlayer2().getScore());

        game3.resetGame();
        game3.updatePoints();

        board3[0][0] = 2;
        board3[0][1] = 1;
        board3[0][2] = 1;
        board3[0][3] = 1;

        game3.updatePoints();
        assertEquals(1, game3.getPlayer1().getScore());

        board3[0][0] = 1;
        board3[1][1] = 2;
        board3[2][2] = 2;
        board3[3][3] = 2;

        game3.updatePoints();
        assertEquals(1, game3.getPlayer2().getScore());

        game3.resetGame();
        game3.updatePoints();

        board3[0][0] = 2;
        board3[1][0] = 1;
        board3[2][0] = 1;
        board3[3][0] = 1;

        game3.updatePoints();
        assertEquals(1, game3.getPlayer1().getScore());

        board3[0][0] = 2;
        board3[1][1] = 2;
        board3[2][2] = 2;
        board3[3][3] = 1;

        game3.updatePoints();
        assertEquals(1, game3.getPlayer2().getScore());

        game.resetGame();

        board[0][3] = 1;
        board[1][2] = 1;
        board[2][1] = 1;
        board[3][0] = 2;
        game.updatePoints();
        assertEquals(1, game.getPlayer1().getScore());

        board[0][3] = 2;
        board[1][2] = 1;
        board[2][1] = 1;
        board[3][0] = 1;
        game.updatePoints();
        assertEquals(1, game.getPlayer1().getScore());

        game.resetGame();
        board[0][1] = 1;
        board[1][1] = 1;
        board[2][1] = 1;
        board[3][1] = 2;
        game.updatePoints();
        assertEquals(1, game.getPlayer1().getScore());
    }

    @Test
    public void testGetPlayerTurn() {
        Game game = new Game();

        assertEquals(1, game.getPlayerTurn());

        game.nextTurn();
        assertEquals(2, game.getPlayerTurn());

        game.nextTurn();
        assertEquals(1, game.getPlayerTurn());
    }

    @Test
    public void testTurnText() {
        Game game = new Game();

        assertEquals("C'est au tour de X de jouer!", game.getTurnText());

        game.nextTurn();
        assertEquals("C'est au tour de O de jouer!", game.getTurnText());

        for (int row = 0; row < game.getBoard().getGameBoard().length; row++) {
            for (int column = 0; column < game.getBoard().getGameBoard()[0].length; column++) {
                game.getBoard().getGameBoard()[row][column] = 1;
            }
        }
        game.updatePoints();
        assertEquals("Le joueur 1 (X) gagne la partie avec " + game.getPlayer1().getScore() +
                " points!", game.getTurnText());

        for (int row = 0; row < game.getBoard().getGameBoard().length; row++) {
            for (int column = 0; column < game.getBoard().getGameBoard()[0].length; column++) {
                game.getBoard().getGameBoard()[row][column] = 2;
            }
        }
        game.updatePoints();
        assertEquals("Le joueur 2 (O) gagne la partie avec " + game.getPlayer2().getScore() +
                " points!", game.getTurnText());

        for (int row = 0; row < game.getBoard().getGameBoard().length; row++) {
            for (int column = 0; column < game.getBoard().getGameBoard()[0].length; column++) {
                game.getBoard().getGameBoard()[row][column] = 3;
            }
        }
        game.updatePoints();
        assertEquals("La partie est nulle, aucun joueur ne gagne!", game.getTurnText());
    }

    @Test
    public void testCheckForEndGame() {
        Game game = new Game();

        assertFalse(game.checkForEndGame());

        for (int row = 0; row < game.getBoard().getGameBoard().length; row++) {
            for (int column = 0; column < game.getBoard().getGameBoard()[0].length; column++) {
                game.getBoard().getGameBoard()[row][column] = 1;
            }
        }

        assertTrue(game.checkForEndGame());
    }

    @Test
    public void testGetPointsText() {
        Game game = new Game();

        assertEquals("Joueur 1 (X) : 0 points", game.getPointsText(game.getPlayer1()));
        assertEquals("Joueur 2 (O) : 0 points", game.getPointsText(game.getPlayer2()));
    }

    @Test
    public void testGetInstance() {
        Game instance1 = Game.getInstance();
        Game instance2 = Game.getInstance();

        assertSame(instance1, instance2);
        assertNotNull(instance1);
        assertNotNull(instance2);

        Game otherGame = new Game();
        assertNotSame(instance1, otherGame);
    }
}
