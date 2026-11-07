package Entidades;

import Main.Controle;

import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.EOFException;
import java.io.IOException;

public class BolaNegra {
    public int speedBNN = 5, posxBN = -40, posyBN = -40, distanciaAtaque = 15;
    public int larguraBN = 10, alturaBN = 10; boolean balaAtiva;
    Controle controle;
    Protagonista protagonista;
    Image tiro;

    public BolaNegra(Protagonista pt, Controle c) {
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


    public void tiro(){
        if (balaAtiva){
            if (posxBN < 640){
                posxBN += distanciaAtaque;
            }
            else {
                balaAtiva = false;
            }
        }
        if (controle.ataqueDireito){
            posxBN = protagonista.posx + 30;
            posyBN = protagonista.posy + 15;
            balaAtiva = true;

        }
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
