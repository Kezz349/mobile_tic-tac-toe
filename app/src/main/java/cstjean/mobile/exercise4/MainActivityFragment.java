package cstjean.mobile.exercise4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.gridlayout.widget.GridLayout;

/**
 * Classe du fragment qui contient la vue du jeu.
 */
public class MainActivityFragment extends Fragment {

    /**
     * Variable game qui gère la logique interne du jeu.
     */
    private final Game game = Game.getInstance();

    /**
     * Liste de toutes les cases jouables de la planche de jeu.
     */
    private ImageButton[] gridButtons;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_main_activity, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setUpGridButtons();
        setUpResetButton();
        updateInterface();
    }

    private void setUpGridButtons() {
        GridLayout gameGrid = getView().findViewById(R.id.gameGrid);

        int[][] board = game.getBoard().getGameBoard();
        int rows = board.length;
        int columns = board[0].length;

        gridButtons = new ImageButton[rows * columns];

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                ImageButton button = new ImageButton(getView().getContext());
                button.setBackgroundResource(android.R.color.transparent);
                button.setPadding(0, 0, 0, 0);
                button.setContentDescription(getString(R.string.bouton_de_jeu));
                button.setScaleType(ImageView.ScaleType.FIT_CENTER);
                button.setForeground(getContext().getDrawable(R.drawable.tile_ripple));

                if (board[row][column] == 1) {
                    button.setImageResource(R.drawable.tile_x);
                } else if (board[row][column] == 2) {
                    button.setImageResource(R.drawable.tile_o);
                } else {
                    button.setImageResource(R.drawable.tile_empty_selector);
                }
                button.setEnabled(board[row][column] == 0);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                        GridLayout.spec(row, 1, GridLayout.FILL, 1f),
                        GridLayout.spec(column, 1, GridLayout.FILL, 1f)
                );
                params.width = 0;
                params.height = 0;
                params.setMargins(0, 0, 0, 0);

                gameGrid.addView(button, params);

                int index = row * columns + column;
                button.setContentDescription("btn_" + row + "," + column);
                gridButtons[index] = button;
                setUpButton(button, row, column);
            }
        }
    }

    private void setUpButton(ImageButton gridButton, int row, int column) {
        gridButton.setOnClickListener(view -> {
            game.getBoard().getGameBoard()[row][column] = game.getPlayerTurn();

            if (game.getPlayerTurn() == 1) {
                gridButton.setImageResource(R.drawable.tile_x);

            } else {
                gridButton.setImageResource(R.drawable.tile_o);
            }

            gridButton.setEnabled(false);
            game.nextTurn();
            game.updatePoints();
            updateInterface();
        });
    }

    private void setUpResetButton() {
        Button resetButton = getView().findViewById(R.id.resetButton);

        resetButton.setOnClickListener(view -> {
            game.resetGame();
            resetInterface();
        });
    }

    private void resetInterface() {
        for (ImageButton gridButton : gridButtons) {
            gridButton.setImageResource(R.drawable.tile_empty_selector);
            gridButton.setEnabled(true);
            updateInterface();
        }
    }

    private void updateInterface() {
        TextView turnText = getView().findViewById(R.id.turnText);
        String turnTextString = game.getTurnText();
        turnText.setText(turnTextString);

        TextView pointsPlayer1 = getView().findViewById(R.id.pointsPlayer1);
        Player player1 = game.getPlayer1();
        String player1PointsText = game.getPointsText(player1);
        pointsPlayer1.setText(player1PointsText);

        TextView pointsPlayer2 = getView().findViewById(R.id.pointsPlayer2);
        Player player2 = game.getPlayer2();
        String player2PointsText = game.getPointsText(player2);
        pointsPlayer2.setText(player2PointsText);

        int playerTurn = game.getPlayerTurn();
        View cardPlayer1 = getView().findViewById(R.id.cardPlayer1);
        View cardPlayer2 = getView().findViewById(R.id.cardPlayer2);

        if (game.checkForEndGame()) {
            int winningPlayer = game.getWinningPlayer();

            cardPlayer1.setBackgroundResource(winningPlayer == 1 ? R.drawable.card_score_x_active : R.drawable.card_score_x);
            cardPlayer2.setBackgroundResource(winningPlayer == 2 ? R.drawable.card_score_o_active : R.drawable.card_score_o);
        } else if (playerTurn == 1) {
            cardPlayer1.setBackgroundResource(R.drawable.card_score_x_active);
            cardPlayer2.setBackgroundResource(R.drawable.card_score_o);
        } else {
            cardPlayer1.setBackgroundResource(R.drawable.card_score_x);
            cardPlayer2.setBackgroundResource(R.drawable.card_score_o_active);
        }

        ImageView endGameBadge = getView().findViewById(R.id.endGameBadge);
        if (game.checkForEndGame()) {
            int winningPlayer = game.getWinningPlayer();

            if (winningPlayer == 1) {
                endGameBadge.setImageResource(R.drawable.badge_victory_x);
            } else if (winningPlayer == 2) {
                endGameBadge.setImageResource(R.drawable.badge_victory_o);
            } else {
                endGameBadge.setImageResource(R.drawable.badge_draw);
            }
        } else {
            endGameBadge.setImageResource(R.drawable.badge_in_progress);
        }
    }
}