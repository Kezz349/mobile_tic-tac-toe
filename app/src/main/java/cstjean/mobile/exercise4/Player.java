package cstjean.mobile.exercise4;

/**
 * Classe pour les joueurs du jeu.
 */
public class Player {
    /**
     * Score du joueur.
     */
    private int score = 0;

    /**
     * Tag du joueur pour les analyser cases de la planche.
     */
    private final int tag;

    public int getTag() {
        return tag;
    }

    public int getScore() {
        return score;
    }

    /**
     * Constructeur du joueur.
     *
     * @param tag Le tag du joueur du nouveau joueur.
     */
    public Player(int tag) {
        this.tag = tag;
    }

    /**
     * Methode pour ajouter des points.
     *
     * @param newScore Le nouveau score du joueur.
     */
    public void setScore(int newScore) {
        this.score = newScore;
    }
}
