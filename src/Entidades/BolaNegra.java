package Entidades;

import Main.Controle;

import java.awt.*;

public class BolaNegra {
    public int speedBNN = 5, posxBN = 100, posyBN = 100, distanciaAtaque = 5;
    public int larguraBN = 10, alturaBN = 10;
    Controle controle;
    Protagonista protagonista;

    public BolaNegra(Protagonista pt, Controle c) {
        controle = c;
        protagonista = pt;
    }

    public void skinBN(Graphics g){
        g.setColor(Color.BLACK);
        g.fillOval(posxBN,posyBN,larguraBN,alturaBN);
    }



    public void ataqueBN(){
        distanciaAtaque = 4;
        if (controle.ataqueDireito == true ){

            posxBN += distanciaAtaque;
        }
        if (controle.ataqueEsquerdo == true ){

            posxBN -= distanciaAtaque;
        }
        if (controle.ataqueCima == true ){

            posyBN -= distanciaAtaque;
        }
        if (controle.ataqueBaixo == true ){

            posyBN += distanciaAtaque;
        }
        
        if (posyBN < protagonista.posy - 40){
            posyBN = protagonista.posy -40;
        }
        if (posyBN > protagonista.posy + 40){
            posyBN = protagonista.posy +40;
        }
        if (posxBN > protagonista.posx + 40){
            posxBN = protagonista.posx +40;
        }
        if (posxBN <   protagonista.posx - 40){
            posxBN = protagonista.posx - 40;
        }

    }

}
