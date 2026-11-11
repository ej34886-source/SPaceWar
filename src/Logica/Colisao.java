package Logica;

import Entidades.BolaNegra;
import Entidades.Inimigo;
import Entidades.Protagonista;

import java.awt.*;

public class Colisao {
    Protagonista protagonista;
    Inimigo inimigo;
    GeradorTiro geradorTiro;
    public Colisao(Protagonista p, Inimigo in, GeradorTiro geradorTiro ){
        protagonista = p;
        inimigo = in;
        this.geradorTiro = geradorTiro;


    }
    public Colisao(Protagonista p, Inimigo in ) {
        protagonista = p;
        inimigo = in;

    }
    public void colisaoBN() {
        Rectangle inimigoH = new Rectangle(inimigo.inimigoX, inimigo.inimigoY, inimigo.larguraInimigo, inimigo.alturaInimigo);
        Rectangle tiro;

        for (int i = geradorTiro.listaTiro.size()-1;i >= 0;i--){
            BolaNegra bolaNegra;
            bolaNegra = geradorTiro.listaTiro.get(i);
            tiro = new Rectangle(bolaNegra.posxBN,bolaNegra.posyBN,bolaNegra.larguraBN,bolaNegra.alturaBN);
            if (tiro.intersects(inimigoH)){
                inimigo.inimigoX = 400;
                geradorTiro.listaTiro.remove(i);

            }

        }


    }
}
