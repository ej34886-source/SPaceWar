package Entidades;

import Main.Controle;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Protagonista {
    Controle controle;
    Image sprite;
    Image coracao;
    Image caveira;


    public int posx = 100; public int posy = 100; public int speed = 5;
    public int largura = 30; public int altura = 30;
    protected int quadroAtual = 0;
    public int vidaProtagonista = 3;
    public int ponto = 0;
    Inimigo inimigo;

    public void skinProtagonista(Graphics g){
        g.drawImage(sprite,posx,posy,40,40,null);
        largura = 15;
        altura = 15;
    }


    public Protagonista(Controle controle){
        this.controle = controle;
        try {
           sprite = ImageIO.read(new File("Sprites/protagonista.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.inimigo = inimigo;

        try {
            coracao = ImageIO.read(new File("Sprites/vida.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            caveira = ImageIO.read(new File("Sprites/caveira.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void desenharCeC(Graphics g){
        g.drawImage(coracao,0,0,21,21,null);
        g.drawImage(caveira,590,0,21,21,null);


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

