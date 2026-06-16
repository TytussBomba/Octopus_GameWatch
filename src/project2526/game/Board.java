package project2526.game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Board implements KeyListener {
    private boolean hasTreasure;
    public int[][] board;
    public int score;

    public Board() {
        this.hasTreasure = false;
        this.board = new int[][]{
                {3, 0},
                {0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0}
        };
        this.score = 0;
    }


    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            if (board[0][1] > 1) {
                board[0][1]--;
                System.out.println(board[0][1]);
            }

            else if (board[0][1] == 1 && hasTreasure) {
                board[0][1]--;
                System.out.println(board[0][1]);
                for (int i = 0; i < 3; i++) {
                    PlusOneEvent();
                }
                hasTreasure = false;
            }
        }

        if (code == KeyEvent.VK_RIGHT) {
            if (board[0][1] < 5) {
                board[0][1]++;
                System.out.println(board[0][1]);
            }

            else if (board[0][1] == 5) {
                hasTreasure = true;
                PlusOneEvent();
            }

        }
    }

    public void PlusOneEvent() {
        score++;
        System.out.println("score: " + score);
        //TODO 01 INKREMENTACJA LICZNIKA
    }


    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }


}
