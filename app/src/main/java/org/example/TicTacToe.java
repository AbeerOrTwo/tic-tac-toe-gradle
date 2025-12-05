package org.example;

import java.awt.EventQueue;

public class TicTacToe {
    public static void main(String[] args) {
        // Start the GUI on the event-dispatch thread
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GameFrame();
            }
        });
    }
}

