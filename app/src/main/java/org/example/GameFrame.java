package org.example;

import javax.swing.*;
import java.awt.*;

/**
 * Main window for the game.
 * Handles player names, status text, and statistics.
 */
public class GameFrame extends JFrame {

    private JTextField statusField;
    private BoardPanel boardPanel;

    private String player1Name;
    private String player2Name;

    private StatsManager statsManager;

    public GameFrame() {
        super("Tic Tac Toe");
        setLayout(new BorderLayout());

        statsManager = new StatsManager();

        statusField = new JTextField();
        statusField.setEditable(false);

        boardPanel = new BoardPanel(this);

        add(boardPanel, BorderLayout.CENTER);
        add(statusField, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(400, 400, 300, 300);

        // Ask for first pair of nicknames and start
        startNewMatch();

        setVisible(true);
    }

    /**
     * Ask for nicknames and show their current stats.
     * Then reset the board for a new game.
     */
    public void startNewMatch() {
        player1Name = JOptionPane.showInputDialog(this, "Enter nickname for Player 1:");
        if (player1Name == null || player1Name.trim().isEmpty()) {
            player1Name = "Player 1";
        }

        player2Name = JOptionPane.showInputDialog(this, "Enter nickname for Player 2:");
        if (player2Name == null || player2Name.trim().isEmpty()) {
            player2Name = "Player 2";
        }

        int[] p1Stats = statsManager.getStats(player1Name); // [wins, losses]
        int[] p2Stats = statsManager.getStats(player2Name);

        String message =
                player1Name + " - Wins: " + p1Stats[0] + ", Losses: " + p1Stats[1] + "\n" +
                player2Name + " - Wins: " + p2Stats[0] + ", Losses: " + p2Stats[1];

        JOptionPane.showMessageDialog(this, message, "Player Statistics",
                                      JOptionPane.INFORMATION_MESSAGE);

        setStatusText(player1Name + "'s Turn");

        // Reset board for this match
        boardPanel.resetBoard();
    }

    public String getPlayerName(int id) {
        if (id == 1) {
            return player1Name;
        } else {
            return player2Name;
        }
    }

    public void setStatusText(String text) {
        statusField.setText(text);
    }

    public void showTurn(int playerId) {
        String name = getPlayerName(playerId);
        setStatusText(name + "'s Turn");
    }

    /**
     * Called by the board when a game finishes.
     *
     * @param winnerId  1 or 2 for winner, 0 for draw
     * @param isDraw    true if the game is a draw
     */
    public void gameFinished(int winnerId, boolean isDraw) {
        if (isDraw) {
            JOptionPane.showMessageDialog(this, "Draw!");
        } else {
            String winnerName = getPlayerName(winnerId);
            String loserName  = getPlayerName(winnerId == 1 ? 2 : 1);

            JOptionPane.showMessageDialog(this, winnerName + " wins!");

            // Update stats and save to file
            statsManager.recordGame(winnerName, loserName);
        }

        // After each game, ask for new nicknames and start a new match
        startNewMatch();
    }
}

