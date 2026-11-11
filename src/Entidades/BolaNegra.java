package Entidades;

import Main.Controle;

import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;

public class BolaNegra {
    public int posxBN , posyBN , distanciaAtaque;
    public int larguraBN = 10, alturaBN = 10;

    Controle controle;
    Protagonista protagonista;
    Image tiro;








    public BolaNegra( Protagonista pt, Controle c,int posxBN, int posyBN) {
        this.posxBN = posxBN;
        this.posyBN = posyBN;
        controle = c;
        protagonista = pt;
        try {
            tiro = ImageIO.read(new File("Sprites/tirop.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }




    }

    public void skinBN(Graphics g){
        g.drawImage(tiro,posxBN,posyBN,larguraBN,alturaBN,null);




    }


   /* public void ataqueBN(){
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

    } */

}
