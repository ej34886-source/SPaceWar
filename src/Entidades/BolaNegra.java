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
    private boolean balaAtiva;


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
    public void tiro(){
        ArrayList<BolaNegra> listaTiro = new ArrayList<>();
        BolaNegra bolaNegra1;


        if (controle.ataqueDireito) {

            balaAtiva = true;
            bolaNegra1 = new BolaNegra(protagonista, controle, protagonista.posx, protagonista.posy);
            bolaNegra1.posxBN = protagonista.posx + 30;
            bolaNegra1.posyBN = protagonista.posy + 15;
            listaTiro.add(bolaNegra1);
        }

        for (int i = listaTiro.size()-1;i >=0;i--){
            BolaNegra b = listaTiro.get(i);
            if (b.posxBN < 640) {
                b.distanciaAtaque = 15;
                b.posxBN += b.distanciaAtaque;
            } else {
                listaTiro.remove(i);
            }
        }

    }

    public void skinBN(Graphics g){
        g.drawImage(tiro,posxBN,posyBN,larguraBN,alturaBN,null);
        for (int i = 0; i < listaTiro.size();i++){
            listaTiro.get(i).skinBN(g);
        }

    }


}
