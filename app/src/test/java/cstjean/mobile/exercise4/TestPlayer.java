package cstjean.mobile.exercise4;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Classe pour les tests concernant la class player (les joueurs).
 */
public class TestPlayer {
    @Test
    public void testCreate() {
        Player player = new Player(1);

        assertEquals(1, player.getTag());
    }

    @Test
    public void testScore() {
        Player player = new Player(1);
        assertEquals(0, player.getScore());
    }

    @Test
    public void testGetTag() {
        Player player = new Player(2);

        assertEquals(2, player.getTag());
    }

    @Test
    public void testGetScore() {
        Player player = new Player(1);
        player.setScore(55);

        assertEquals(55, player.getScore());
    }

    @Test
    public void testSetScore() {
        Player player = new Player(2);
        player.setScore(5);

        player.setScore(8);

        assertEquals(8, player.getScore());
    }
}
