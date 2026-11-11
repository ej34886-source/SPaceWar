package Entidades;

import Main.Controle;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Protagonista {
    Controle controle;
    Image sprite;


    public int posx = 100; public int posy = 100; public int speed = 5;
    public int largura = 30; public int altura = 30;
    protected int quadroAtual = 0;
    public int vidaProtagonista = 3;

    public void skinProtagonista(Graphics g){
        g.setColor(Color.cyan);
        g.drawImage(sprite,posx,posy,40,40,null);
        largura = 15;
        altura = 15;

    }

    public Protagonista(Controle c){
        controle = c;
        try {
           sprite = ImageIO.read(new File("Sprites/protagonista.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void mover() {

        if (controle.cima == true) {
            posy -= speed;
        }
        if (controle.baixo == true) {
            posy += speed;
        }
        if (controle.direita == true) {
            posx += speed;
        }
        if (controle.esquerda == true) {
            posx -= speed;
        }

        if (posx < 0) {
            posx = 0;
        }
        if (posy < 0) {
            posy = 0;
        }
        if (posx > 605) {
            posx = 605;
        }
        if (posy > 402) {
            posy = 402;
        }

    }
}

