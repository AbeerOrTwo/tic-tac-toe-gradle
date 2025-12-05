package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 3x3 tic-tac-toe board.
 * Handles clicks, turns, and win/draw checks.
 */
public class BoardPanel extends JPanel implements ActionListener {

    private JButton[][] cells = new JButton[3][3];
    private int[][] owners = new int[3][3]; // 0 = empty, 1 = player1, 2 = player2

    private int currentPlayer = 1;
    private int moveCount = 0;

    private GameFrame frame;

    public BoardPanel(GameFrame frame) {
        this.frame = frame;
        setLayout(new GridLayout(3, 3));
        initializeBoard();
    }

    private void initializeBoard() {
        removeAll();
        moveCount = 0;
        currentPlayer = 1;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                owners[r][c] = 0;

                JButton b = new JButton();
                b.setFont(b.getFont().deriveFont(Font.BOLD, 36f));
                b.setActionCommand(r + "," + c);
                b.addActionListener(this);

                cells[r][c] = b;
                add(b);
            }
        }

        revalidate();
        repaint();
    }

    public void resetBoard() {
        initializeBoard();
        frame.showTurn(1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        moveCount++;

        String cmd = e.getActionCommand();
        String[] parts = cmd.split(",");
        int r = Integer.parseInt(parts[0]);
        int c = Integer.parseInt(parts[1]);

        owners[r][c] = currentPlayer;

        JButton b = cells[r][c];
        b.setText(currentPlayer == 1 ? "X" : "O");
        b.setEnabled(false);

        if (checkWinner(r, c)) {
            frame.gameFinished(currentPlayer, false);
            return;
        }

        if (moveCount == 9) {
            frame.gameFinished(0, true);
            return;
        }

        // Switch player
        if (currentPlayer == 1) {
            currentPlayer = 2;
        } else {
            currentPlayer = 1;
        }

        frame.showTurn(currentPlayer);
    }

    private boolean checkWinner(int row, int col) {
        int p = owners[row][col];

        // row
        if (owners[row][0] == p && owners[row][1] == p && owners[row][2] == p) {
            return true;
        }

        // column
        if (owners[0][col] == p && owners[1][col] == p && owners[2][col] == p) {
            return true;
        }

        // main diagonal
        if (row == col) {
            if (owners[0][0] == p && owners[1][1] == p && owners[2][2] == p) {
                return true;
            }
        }

        // other diagonal
        if (row + col == 2) {
            if (owners[0][2] == p && owners[1][1] == p && owners[2][0] == p) {
                return true;
            }
        }

        return false;
    }
}

