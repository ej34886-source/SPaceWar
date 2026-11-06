package Logica;

import Entidades.BolaNegra;
import Entidades.Inimigo;
import Entidades.Protagonista;
import Main.Controle;

import java.awt.*;

public class Colisao {
    Protagonista protagonista;
    Inimigo inimigo;
    BolaNegra bolaNegra;
    public Colisao(Protagonista p, Inimigo in, BolaNegra bn){
        protagonista = p;
        inimigo = in;
        bolaNegra = bn;


    }




    Rectangle inimigoHB;
    Rectangle bolaNegrA;




    public void colisaoBN(){
        Rectangle inimigoHB = new Rectangle(inimigo.inimigoX,inimigo.inimigoY,inimigo.larguraInimigo,inimigo.alturaInimigo);
        Rectangle bolaNegrA = new Rectangle(bolaNegra.posxBN,bolaNegra.posyBN,bolaNegra.larguraBN,bolaNegra.alturaBN);
        if (inimigoHB.intersects(bolaNegrA)){
            inimigo.inimigoX = 400;
        }
    }

}
