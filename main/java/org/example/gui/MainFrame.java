package org.example.gui;

import org.example.Bomb;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame implements ActionListener {

    //Fields
        public HomePanel h = new HomePanel();
        public GamePanel g = new GamePanel();

    //Constructor
        public MainFrame () {

            //Frame settings
                super("Falling Bombs");
                /*
                    Fullscreen:
                    setSize(Toolkit.getDefaultToolkit().getScreenSize());
                    setExtendedState(JFrame.MAXIMIZED_BOTH);
                */
                setSize(750, 1000);
                setLayout(null);
                setResizable(false);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                //Buttons
                    h.game.addActionListener(this);
                    g.home.addActionListener(this);

                add(h);

            setVisible(true);
        }

    //Methods
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == h.game) {
                g.gameStatus = 0;
                g.setTheme(h.selectedtheme);
                add(g);
                remove(h);
            }
            if (e.getSource() == g.home) {
                add(h);
                g.resetGame();
                g.gameStatus = 1;
                remove(g);
            }
        }
}