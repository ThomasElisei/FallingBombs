package org.example.gui;

import org.example.Bomb;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

public class HomePanel extends JPanel implements ActionListener {

    //Fields
        //Utilities
            private int homeStatus = 0;

            private int posImg1 = -1000;
            private int posImg2 = 0;

            public int selectedtheme = 0;

            private ArrayList<Bomb> bombs = new ArrayList<>();
            private long lastBombTime = 0;
            private long bombDeployTime = 3000;

            public JButton game = new JButton();
            private JButton themes = new JButton();
                public JButton themeRnd = new JButton();
                public JButton theme1 = new JButton();
                public JButton theme2 = new JButton();
                public JButton theme3 = new JButton();
                public JButton theme4 = new JButton();
                public JButton theme5 = new JButton();
            private JButton settings = new JButton();
            private JButton goBack = new JButton();

        //Images
            private Image backgroundImg = new ImageIcon(getClass().getResource("/home_background.png")).getImage();
            private Image backgroundVFX = new ImageIcon(getClass().getResource("/home_vfx.png")).getImage();
            private Image[] bombsImg  = new Image[5];

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                removeAll();

                //Background
                    g.drawImage(backgroundImg,0,posImg1,750,1000,this);
                    g.drawImage(backgroundImg,0,posImg2,750,1000,this);
                    g.drawImage(backgroundVFX,0,0,750,1000,this);

                //Extra elements
                    for (Bomb bomb : bombs) {
                        g.drawImage(bomb.icon,bomb.posX-37,bomb.posY,75,75,this);
                    }

                //Buttons
                    g.setColor(new Color(230,47,68,213));
                    g.setFont(new Font("Consolas",Font.BOLD,100));
                    if (homeStatus == 0) {
                        g.fillRoundRect(170,325,400,425,25,25);
                        g.setColor(new Color(255,255,255,213));
                        g.fillRoundRect(150,75,450,135,25,25);
                        g.setFont(new Font("Consolas",Font.BOLD,20));
                        g.drawString("made by RESK-5",380,730);
                        g.setFont(new Font("Consolas",Font.BOLD,100));
                        g.drawString("Bombs",230,290);
                        g.setColor(new Color(230,47,68,213));
                        g.drawString("Falling",175,175);
                        add(game);
                        add(themes);
                        add(settings);

                    } else if (homeStatus == 1) {
                        g.fillRoundRect(70,150,600,575,25,25);
                        g.setColor(new Color(255,255,255,213));
                        g.drawString("Themes",215,260);
                        g.setFont(new Font("Consolas",Font.BOLD,30));
                        g.drawString("MORE COMING SOON!",235,695);
                        add(goBack);
                        add(themeRnd);
                        add(theme1);
                        add(theme2);
                        add(theme3);
                        add(theme4);
                        add(theme5);

                    } else {
                        g.fillRoundRect(70,150,600,575,25,25);
                        g.setColor(new Color(255,255,255,213));
                        g.drawString("Settings",150,260);
                        add(goBack);
                    }
            }

        //Constructor
            public HomePanel () {
                setBounds(0,0,750,1000);
                setLayout(null);

                //Images
                    bombsImg[0] = new ImageIcon(getClass().getResource("/basic_bomb.png")).getImage();
                    bombsImg[1] = new ImageIcon(getClass().getResource("/fossil_bomb.png")).getImage();
                    bombsImg[2] = new ImageIcon(getClass().getResource("/basic_bomb.png")).getImage();
                    bombsImg[3] = new ImageIcon(getClass().getResource("/basic_bomb.png")).getImage();
                    bombsImg[4] = new ImageIcon(getClass().getResource("/basic_bomb.png")).getImage();

                //Buttons
                    game.setBounds(220,350,300,100);
                    game.setFocusable(false);
                    game.setBorderPainted(false);
                    game.setFocusPainted(false);
                    game.setContentAreaFilled(false);
                    game.setIcon(new ImageIcon(getClass().getResource("/play_button.png")));

                    themes.setBounds(220,475,300,100);
                    themes.setFocusable(false);
                    themes.addActionListener(this);
                    themes.setBorderPainted(false);
                    themes.setFocusPainted(false);
                    themes.setContentAreaFilled(false);
                    themes.setIcon(new ImageIcon(getClass().getResource("/themes_button.png")));
                        themeRnd.setBounds(95,295,262,100);
                        themeRnd.setFocusable(false);
                        themeRnd.addActionListener(this);
                        themeRnd.setBorderPainted(false);
                        themeRnd.setFocusPainted(false);
                        themeRnd.setContentAreaFilled(false);
                        themeRnd.setIcon(new ImageIcon(getClass().getResource("/rnd_theme.png")));
                        theme1.setBounds(383,295,262,100);
                        theme1.setFocusable(false);
                        theme1.addActionListener(this);
                        theme1.setBorderPainted(false);
                        theme1.setFocusPainted(false);
                        theme1.setContentAreaFilled(false);
                        theme1.setIcon(new ImageIcon(getClass().getResource("/basic_theme.png")));
                        theme2.setBounds(95,420,262,100);
                        theme2.setFocusable(false);
                        theme2.addActionListener(this);
                        theme2.setBorderPainted(false);
                        theme2.setFocusPainted(false);
                        theme2.setContentAreaFilled(false);
                        theme2.setIcon(new ImageIcon(getClass().getResource("/fossil_theme.png")));
                        theme3.setBounds(383,420,262,100);
                        theme3.setFocusable(false);
                        //theme3.addActionListener(this);
                        theme3.setBorderPainted(false);
                        theme3.setFocusPainted(false);
                        theme3.setContentAreaFilled(false);
                        theme3.setIcon(new ImageIcon(getClass().getResource("/locked_theme.png")));
                        theme4.setBounds(95,545,262,100);
                        theme4.setFocusable(false);
                        //theme4.addActionListener(this);
                        theme4.setBorderPainted(false);
                        theme4.setFocusPainted(false);
                        theme4.setContentAreaFilled(false);
                        theme4.setIcon(new ImageIcon(getClass().getResource("/locked_theme.png")));
                        theme5.setBounds(383,545,262,100);
                        theme5.setFocusable(false);
                        //theme5.addActionListener(this);
                        theme5.setBorderPainted(false);
                        theme5.setFocusPainted(false);
                        theme5.setContentAreaFilled(false);
                        theme5.setIcon(new ImageIcon(getClass().getResource("/locked_theme.png")));

                    settings.setBounds(220,600,300,100);
                    settings.setFocusable(false);
                    settings.addActionListener(this);
                    settings.setBorderPainted(false);
                    settings.setFocusPainted(false);
                    settings.setContentAreaFilled(false);
                    settings.setIcon(new ImageIcon(getClass().getResource("/settings_button.png")));

                    goBack.setBounds(25,25,70,70);
                    goBack.setFocusable(false);
                    goBack.addActionListener(this);
                    goBack.setBorderPainted(false);
                    goBack.setFocusPainted(false);
                    goBack.setContentAreaFilled(false);
                    goBack.setIcon(new ImageIcon(getClass().getResource("/goBack_button.png")));

                startBackgroundAnim();
            }

        //Methods
            private void startBackgroundAnim () { //tiene i 60fps
                new Timer(16, e -> {
                    posImg1 += 2;
                    if (posImg1 >= 1000) {
                        posImg1 -= 2000;
                    }
                    posImg2 += 2;
                    if (posImg2 >= 1000) {
                        posImg2 -= 2000;
                    }

                    //Background elements animation
                        long now = System.currentTimeMillis();
                        if (now-lastBombTime>=bombDeployTime) {
                            lastBombTime = now;
                            if (selectedtheme == -1) {
                                bombs.add(new Bomb(false,bombsImg[new Random().nextInt(0,2)]));
                            } else {
                                bombs.add(new Bomb(false,bombsImg[selectedtheme]));
                            }
                        }
                        for (int i=bombs.size()-1; i>=0; i--) {
                            bombs.get(i).update();
                            if (bombs.get(i).posY > 1000) {
                                bombs.remove(bombs.get(i));
                            }
                        }

                    repaint();
                }).start();
            }

            //Aggiornamento stati tramite button
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (e.getSource() == themes) {
                        homeStatus = 1;
                    }
                    if (e.getSource() == settings) {
                        homeStatus = 2;
                    }
                    if (e.getSource() == goBack) {
                        homeStatus = 0;
                    }
                    if (e.getSource() == themeRnd) {
                        selectedtheme = -1;
                    }
                    if (e.getSource() == theme1) {
                        selectedtheme = 0;
                    }
                    if (e.getSource() == theme2) {
                        selectedtheme = 1;
                    }
                    /*Slot temi aggiuntivi
                    if (e.getSource() == theme3) {
                        selectedtheme = 2;
                    }
                    if (e.getSource() == theme4) {
                        selectedtheme = 3;
                    }
                    if (e.getSource() == theme5) {
                        selectedtheme = 4;
                    }
                    */
                }
}
