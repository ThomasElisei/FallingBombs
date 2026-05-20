package org.example;

import java.awt.*;
import java.util.Random;

public class Bomb {

    //Fields
    private Random rnd = new Random();
    public int speed;
    public int posX;
    public int posY;
    public boolean ground = false;      //Controllo del contatto tra bomba e pavimento
    public boolean exploding = false;   //Stato di visualizzazione icona esplosione
    public long explosionStartTime = 0;
    public Image icon;

    //Constructor
    public Bomb (Boolean isGood, Image icon) {
        this.icon = icon;
        if (isGood) {
            this.speed = -10;
            this.posY = 750;
        } else {
            this.speed = rnd.nextInt(1,3);
            this.posY = -150;
            this.posX = rnd.nextInt(58,693);
        }
    }

    //Methods
    public void update () {        //Metodo per aggiornare la posizione
        this.posY += this.speed;
    }
}