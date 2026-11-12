package Entidades;

import Main.Controle;
import javax.imageio.ImageIO;
import java.io.EOFException;
import java.io.File;

import java.awt.*;
import java.io.IOException;

public class Inimigo {
    Controle controle;
    Protagonista protagonista;
    BolaNegra bolaNegra;
    public int inimigoX = 0, inimigoY = 0, inimigoSpeed = 2,alturaInimigo = 30,larguraInimigo = 30;
    Image inimigoIMG;


    public Inimigo(Controle ct, Protagonista pt){
        controle = ct;
        protagonista = pt;

        try {
            inimigoIMG = ImageIO.read(new File("Sprites/enemy.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    Rectangle inimigoHB = new Rectangle(inimigoX,inimigoY,larguraInimigo,alturaInimigo);

    public void SkinInimigo(Graphics g){
        g.setColor(Color.RED);
        g.drawImage(inimigoIMG,inimigoX,inimigoY,larguraInimigo,alturaInimigo,null);
    }
    public void moverInimigo(){



        if (inimigoX < protagonista.posx){
            inimigoX += inimigoSpeed;
        }
        if (inimigoX > protagonista.posx){
            inimigoX -= inimigoSpeed;
        }
        if (inimigoY < protagonista.posy){
            inimigoY += inimigoSpeed;
        }
        if(inimigoY>protagonista.posy){
            inimigoY-= inimigoSpeed;
        }
    }
}
