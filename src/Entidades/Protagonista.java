package Entidades;

import Main.Controle;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Protagonista {
    Controle controle;
    Image sprite;
    Image[] andandoLD;

    public int posx = 100; public int posy = 100; public int speed = 5;
    public int largura = 30; public int altura = 30;
    protected int quadroAtual = 0;

    public void skinProtagonista(Graphics g){

        g.setColor(Color.cyan);
        g.drawImage(sprite,posx,posy,null);
        largura = 15;
        altura = 15;

    }

    public Protagonista(Controle c){
        controle = c;
        try {
           sprite = ImageIO.read(new File("Sprites/estatico1.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {andandoLD[0] = ImageIO.read(new File("Sprites/passo1.png"));
        andandoLD[1] = ImageIO.read(new File("Sprites/passo2.png"));
        andandoLD[2] = ImageIO.read(new File("Sprites/passo3.png"));
        andandoLD[3] = ImageIO.read(new File("Sprites/passo4.png"));
        andandoLD[4] = ImageIO.read(new File("Sprites/passo5.png"));
    }catch (IOException e){
            throw new RuntimeException((e));
        }}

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

