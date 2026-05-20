package org.example.gui;

import org.example.Bomb;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {

    //Fields
        //Utilities
            public int gameStatus = 0;
            private boolean running = true;

            private int cPos = 375;
            private ArrayList<Bomb> missiles = new ArrayList<>();
            private ArrayList<Bomb> bombs = new ArrayList<>();
            private int points = 0;

            private InputMap im = this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
            private ActionMap am = this.getActionMap();

            private long lastMissileTime = 0;
            private long missileCooldown = 250;
            private long lastBombTime = 0;
            private long bombDeployTime = 1500;

            public JButton home = new JButton();
            private JButton pause = new JButton();
            private JButton audio = new JButton();

        //Images
            private Image backgroundImg = null;
            private Image cannonImg = null;
            private Image missileImg = null;
            private Image bombImg = null;
            private Image explosionImg = new ImageIcon(getClass().getResource("/explosion.png")).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                //Background
                    g.drawImage(backgroundImg,0,0,750,1000,this);

                //Cannon
                    g.drawImage(cannonImg,cPos-50,800,100,100,this);

                //Missiles
                    synchronized (missiles) {
                        for (Bomb missile : missiles) {
                            g.drawImage(missile.icon,missile.posX-25,missile.posY,50,50,this);
                        }
                    }

                //Bombs
                    synchronized (bombs) {
                        for (Bomb bomb : bombs) {
                            if (bomb.exploding) {
                                g.drawImage(explosionImg,bomb.posX-40,bomb.posY,80,80,this);
                            } else {
                                g.drawImage(bomb.icon,bomb.posX-37,bomb.posY,75,75,this);
                            }
                        }
                    }


                //Text
                    g.setColor(new Color(255,255,255,213));
                    if (gameStatus == 0) {
                        g.setFont(new Font("Consolas",Font.BOLD,20));
                        g.drawString("Points: "+points,20,940);

                    } else if (gameStatus == -1) {
                        g.setColor(new Color(230,47,68,213));
                        g.fillRoundRect(70,250,625,250,25,25);
                        g.setColor(new Color(255,255,255,213));
                        g.setFont(new Font("Consolas", Font.BOLD,100));
                        g.drawString("GAME OVER",90,365);
                        g.setFont(new Font("Consolas",Font.BOLD,30));
                        g.drawString("Final Score: "+points,195,420);
                        g.drawString("Press SPACE to restart!",195,455);

                    } else {
                        g.setColor(new Color(230,47,68,213));
                        g.fillRoundRect(70,250,625,250,25,25);
                        g.setColor(new Color(255,255,255,213));
                        g.setFont(new Font("Consolas", Font.BOLD,100));
                        g.drawString("PAUSED",185,365);
                        g.setFont(new Font("Consolas",Font.BOLD,30));
                        g.drawString("Points: "+points,195,420);
                        g.drawString("Press again to continue!",195,455);
                    }
            }

    //Constructor
        public GamePanel() {
            setBounds(0,0,750,1000);
            setLayout(null);

            //Key bindings
                im.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moveLeft");
                im.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moveRight");
                im.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "shoot");

                am.put("moveLeft", new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (gameStatus == 0) {
                            if (cPos-55 >= 20) {
                                cPos -= 10;
                                repaint();
                            }
                        }
                    }
                });
                am.put("moveRight", new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (gameStatus == 0) {
                            if (cPos+55 <= 715) {
                                cPos += 10;
                                repaint();
                            }
                        }
                    }
                });
                am.put("shoot", new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (gameStatus == 0) {
                            long now = System.currentTimeMillis();
                            if (now-lastMissileTime>=missileCooldown) {
                                lastMissileTime = now;
                                Bomb m = new Bomb(true,missileImg);
                                m.posX = cPos;
                                missiles.add(m);
                            }
                        } else if (gameStatus == -1) {
                            resetGame();
                            gameStatus = 0;
                        }
                    }
                });

            //Buttons
                home.setBounds(475,25,70,70);
                home.setFocusable(false);
                home.setBorderPainted(false);
                home.setFocusPainted(false);
                home.setContentAreaFilled(false);
                home.setIcon(new ImageIcon(getClass().getResource("/home_button.png")));
                add(home);
                pause.setBounds(555,25,70,70);
                pause.setFocusable(false);
                pause.addActionListener(this);
                pause.setBorderPainted(false);
                pause.setFocusPainted(false);
                pause.setContentAreaFilled(false);
                pause.setIcon(new ImageIcon(getClass().getResource("/pause_button.png")));
                add(pause);
                audio.setBounds(635,25,70,70);
                audio.setFocusable(false);
                audio.setBorderPainted(false);
                audio.setFocusPainted(false);
                audio.setContentAreaFilled(false);
                audio.setIcon(new ImageIcon(getClass().getResource("/audio_button.png")));
                add(audio);

            startGameLoop();
        }

    //Methods
        private void startGameLoop() {
            new Thread(() -> {
                while (running) {
                    if (gameStatus == 0) {
                        //Logica di aggiornamento sincronizzata
                        synchronized (bombs) {
                            synchronized (missiles) {
                                long now = System.currentTimeMillis();
                                if (now - lastBombTime >= bombDeployTime) {
                                    lastBombTime = now;
                                    bombs.add(new Bomb(false, bombImg));
                                    if (bombDeployTime > 750) bombDeployTime -= 1;
                                }

                                //Aggiornamento posizioni
                                for (Bomb m : missiles) m.update();
                                for (Bomb b : bombs) b.update();

                                checkCollisions();
                                cleanUp();
                            }
                        }
                    }

                    repaint(); //Chiede alla GUI di ridisegnare

                    try {
                        Thread.sleep(16); // Circa 60 FPS
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
        private void checkCollisions () {
            for (int i=missiles.size()-1; i>=0; i--) {
                for (int j=bombs.size()-1; j>=0; j--) {
                    if (new Rectangle(missiles.get(i).posX-25,missiles.get(i).posY,50,50)
                            .intersects(new Rectangle(bombs.get(j).posX-37,bombs.get(j).posY,75,75))) {
                        Bomb b = bombs.get(j);
                        b.exploding = true;
                        b.explosionStartTime = System.currentTimeMillis();
                        missiles.remove(i);
                        points += 50;
                        break;
                    }
                }
            }
        }
        private void cleanUp () {
            for (int i=missiles.size()-1; i>=0; i--) {
                if (missiles.get(i).posY<-50) {
                    missiles.remove(i);
                }
            }
            for (int i=bombs.size()-1; i>=0; i--) {
                Bomb b = bombs.get(i);

                if (b.exploding) {
                    if (System.currentTimeMillis()-b.explosionStartTime>200) {
                        if (b.ground) {
                            gameStatus = -1;
                        }
                        bombs.remove(i);
                    }
                } else if (!b.exploding && b.posY>800) {
                    b.exploding = true;
                    b.ground = true;
                    b.explosionStartTime = System.currentTimeMillis();
                }
            }
        }
        public void resetGame () {
            lastBombTime = 0;
            bombDeployTime = 1500;
            missiles.clear();
            bombs.clear();
            cPos = 375;
            points = 0;
        }
        public void setTheme (int theme) {
            if (theme == -1) {
                theme = new Random().nextInt(0,2);
            }
            if (theme == 0) {
                backgroundImg = new ImageIcon(getClass().getResource("/basic_background.png")).getImage();
                cannonImg = new ImageIcon(getClass().getResource("/basic_cannon.png")).getImage();
                missileImg = new ImageIcon(getClass().getResource("/basic_missile.png")).getImage();
                bombImg = new ImageIcon(getClass().getResource("/basic_bomb.png")).getImage();
            } else if (theme == 1) {
                backgroundImg = new ImageIcon(getClass().getResource("/fossil_background.png")).getImage();
                cannonImg = new ImageIcon(getClass().getResource("/fossil_cannon.png")).getImage();
                missileImg = new ImageIcon(getClass().getResource("/fossil_missile.png")).getImage();
                bombImg = new ImageIcon(getClass().getResource("/fossil_bomb.png")).getImage();
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == pause) {
                if (gameStatus == 0) {
                    gameStatus = 1;
                } else if (gameStatus == 1) {
                    gameStatus = 0;
                }
            }
        }
}