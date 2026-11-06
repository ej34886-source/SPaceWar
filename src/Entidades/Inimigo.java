package Entidades;

import Main.Controle;

import java.awt.*;

public class Inimigo {
    Controle controle;
    Protagonista protagonista;
    BolaNegra bolaNegra;
    public int inimigoX = 0, inimigoY = 0, inimigoSpeed = 2,alturaInimigo = 15,larguraInimigo = 15;


    public Inimigo(Controle ct, Protagonista pt, BolaNegra bn){
        controle = ct;
        protagonista = pt;
        bolaNegra = bn;
    }

    Rectangle inimigoHB = new Rectangle(inimigoX,inimigoY,larguraInimigo,alturaInimigo);

    public void SkinInimigo(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(inimigoX,inimigoY,larguraInimigo,alturaInimigo);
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
