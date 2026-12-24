package cstjean.mobile.exercise4;

import androidx.annotation.VisibleForTesting;
import java.util.Locale;

/**
 * Classe game qui gère la logique interne du jeu.
 */
public class Game {

    /**
     * Instance unique de classe game (singleton) qui reste en mémoire.
     */
    private static Game instance = null;

    /**
     * Methode qui permet d'accéder à l'instance unique de la classe game.
     *
     * @return Retourne l'instance du singleton game.
     */
    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

    /**
     * La classe qui gère la planche du jeu.
     */
    private final Board board;

    /**
     * Joueur 1.
     */
    private final Player player1;

    /**
     * Joueur 2.
     */
    private final Player player2;

    /**
     * Le chiffre qui correspond au tour du jeu.
     */
    private int turnNumber;

    /**
     * Constructeur de la classe game.
     */
    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    Game() {
        board = new Board();

        player1 = new Player(1);
        player2 = new Player(2);
        turnNumber = 1;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public Board getBoard() {
        return board;
    }

    /**
     * Avance le tour.
     */
    public void nextTurn() {
        turnNumber++;
    }

    /**
     * Methode pour recommencer la partie.
     */
    public void resetGame() {
        board.reset();
        turnNumber = 1;
        player1.setScore(0);
        player2.setScore(0);
    }

    /**
     * Methode qui met à jour les points à la fin d'un tour.
     */
    public void updatePoints() {
        int player1Score = calculatePoints(player1);
        player1.setScore(player1Score);

        int player2Score = calculatePoints(player2);
        player2.setScore(player2Score);
    }

    /**
     * Methode qui donne le tag du joueur qui doit jouer son tour.
     *
     * @return Le tag du joueur que c'est son tour de jeu.
     */
    public int getPlayerTurn() {
        return turnNumber % 2 == 1 ? 1 : 2;
    }

    /**
     * Methode qui retourne le texte à afficher à chaque tour.
     *
     * @return La chaine de caractères à afficher.
     */
    public String getTurnText() {
        if (checkForEndGame()) {
            int winningTag = getWinningPlayer();

            if (winningTag == 0) {
                return "La partie est nulle, aucun joueur ne gagne!";
            } else if (winningTag == 1) {
                return "Le joueur 1 (X) gagne la partie avec " + getPlayer1().getScore() + " points!";
            } else {
                return "Le joueur 2 (O) gagne la partie avec " + getPlayer2().getScore() + " points!";
            }
        } else if (getPlayerTurn() == 1) {
            return "C'est au tour de X de jouer!";
        } else {
            return "C'est au tour de O de jouer!";
        }
    }

    /**
     * Methode qui retourne le texte à afficher pour les points du joueur.
     *
     * @param player Le joueur qui possède les points.
     * @return La chaine de caractère à afficher.
     */
    public String getPointsText(Player player) {
        int playerTag = player.getTag();
        int playerPoints = player.getScore();
        return String.format(Locale.getDefault(), "Joueur %d         %d points", playerTag, playerPoints);
    }

    /**
     * Methode qui vérifie si la planche est toute remplie et si la partie est terminé.
     *
     * @return Retourne un vrai ou faux si la partie est terminé.
     */
    public boolean checkForEndGame() {
        for (int row = 0; row < board.getGameBoard().length; row++) {
            for (int column = 0; column < board.getGameBoard()[0].length; column++) {
                if (board.getGameBoard()[row][column] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Methode pour savoir qui est le joueur gagnant ou s'il y a une égalité.
     *
     * @return Le tag du joueur gagnant ou zéro dans le cas où il y a une égalité.
     */
    public int getWinningPlayer() {
        if (player1.getScore() == player2.getScore()) {
            return 0;
        } else if (player1.getScore() > player2.getScore()) {
            return player1.getTag();
        } else {
            return player2.getTag();
        }
    }

    /**
     * Methode qui calcule le nombre de points total pour un joueur.
     *
     * @param player Le joueur dont on doit calculer les points.
     * @return Retourne le nombre de points total que le joueur possède à ce moment.
     */
    public int calculatePoints(Player player) {
        int playerTag = player.getTag();

        int rowPoints = calculateRows(playerTag);
        int columnPoints = calculateColumns(playerTag);
        int mainDiagonalsPoints = calculateMainDiagonals(playerTag);
        int miniDiagonalsPoints = calculateMiniDiagonals(playerTag);

        return rowPoints + columnPoints + mainDiagonalsPoints + miniDiagonalsPoints;
    }

    /**
     * Methode qui calcule le nombre de points qui vient des rangés pour un joueur.
     *
     * @param playerTag Le tag du joueur dont on doit calculer les points.
     * @return Retourne le nombre de points qui vient des rangés.
     */
    private int calculateRows(int playerTag) {
        int rowPoints = 0;

        for (int row = 0; row < board.getGameBoard().length; row++) {
            int streak = 0;

            for (int column = 0; column < board.getGameBoard()[0].length; column++) {
                if (board.getGameBoard()[row][column] == playerTag) {
                    streak++;
                } else {
                    if (streak == 3) {
                        rowPoints++;
                    } 

                    streak = 0;
                }
            }

            if (streak == 3) {
                rowPoints++;
            } else if (streak == 4) {
                rowPoints += 3;
            }
        }

        return rowPoints;
    }

    /**
     * Methode qui calcule le nombre de points qui vient des colonnes pour un joueur.
     *
     * @param playerTag Le tag du joueur dont on doit calculer les points.
     * @return Retourne le nombre de points qui vient des colonnes.
     */
    private int calculateColumns(int playerTag) {
        int columnPoints = 0;

        for (int column = 0; column < board.getGameBoard()[0].length; column++) {
            int streak = 0;

            for (int row = 0; row < board.getGameBoard().length; row++) {
                if (board.getGameBoard()[row][column] == playerTag) {
                    streak++;
                } else {
                    if (streak == 3) {
                        columnPoints++;
                    }

                    streak = 0;
                }
            }

            if (streak == 3) {
                columnPoints++;
            } else if (streak == 4) {
                columnPoints += 3;
            }
        }

        return columnPoints;
    }

    /**
     * Methode qui calcule le nombre de points qui vient des deux grandes diagonales principales pour un joueur.
     *
     * @param playerTag Le tag du joueur dont on doit calculer les points.
     * @return Retourne le nombre de points qui vient des grandes diagonales principales.
     */
    private int calculateMainDiagonals(int playerTag) {
        int leftDiagonalPoints = 0;
        int leftStreak = 0;
        int column1 = 0;
        for (int row = 0; row < board.getGameBoard().length; row++) {
            if (board.getGameBoard()[row][column1] == playerTag) {
                leftStreak++;
            } else {
                if (leftStreak == 3) {
                    leftDiagonalPoints++;
                }

                leftStreak = 0;
            }
            column1++;
        }
        if (leftStreak == 3) {
            leftDiagonalPoints++;
        } else if (leftStreak == 4) {
            leftDiagonalPoints += 3;
        }

        int rightDiagonalPoints = 0;
        int rightStreak = 0;
        int column2 = 0;
        for (int row = 3; row >= 0; row--) {
            if (board.getGameBoard()[row][column2] == playerTag) {
                rightStreak++;
            } else {
                if (rightStreak == 3) {
                    rightDiagonalPoints++;
                }

                rightStreak = 0;
            }
            column2++;
        }
        if (rightStreak == 3) {
            rightDiagonalPoints++;
        } else if (rightStreak == 4) {
            rightDiagonalPoints += 3;
        }

        return leftDiagonalPoints + rightDiagonalPoints;
    }

    /**
     * Methode qui calcule le nombre de points qui vient des quatre petites diagonales.
     *
     * @param playerTag Le tag du joueur dont on doit calculer les points.
     * @return Retourne le nombre de points qui vient des quatre petites diagonales.
     */
    private int calculateMiniDiagonals(int playerTag) {
        int totalPoints = 0;

        if (board.getGameBoard()[0][1] == playerTag &&
                board.getGameBoard()[1][2] == playerTag &&
                board.getGameBoard()[2][3] == playerTag) {
            totalPoints++;
        }

        if (board.getGameBoard()[1][0] == playerTag &&
                board.getGameBoard()[2][1] == playerTag &&
                board.getGameBoard()[3][2] == playerTag) {
            totalPoints++;
        }

        if (board.getGameBoard()[2][0] == playerTag &&
                board.getGameBoard()[1][1] == playerTag &&
                board.getGameBoard()[0][2] == playerTag) {
            totalPoints++;
        }

        if (board.getGameBoard()[3][1] == playerTag &&
                board.getGameBoard()[2][2] == playerTag &&
                board.getGameBoard()[1][3] == playerTag) {
            totalPoints++;
        }

        return totalPoints;
    }
}
