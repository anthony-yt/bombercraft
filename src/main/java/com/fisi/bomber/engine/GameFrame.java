package com.fisi.bomber.engine;

import javax.swing.JFrame;
import java.awt.Dimension;

public class GameFrame extends JFrame {
    public GameFrame(int width, int height, String title){
        setTitle(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Game game = new Game(width, height);
        add(game);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        game.start();
    }
}
