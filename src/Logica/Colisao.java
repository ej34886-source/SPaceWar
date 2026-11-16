package Logica;

import Entidades.BolaNegra;
import Entidades.Inimigo;
import Entidades.Protagonista;

import java.awt.*;

public class Colisao {
    Protagonista protagonista;
    Inimigo inimigo;
    GeradorTiro geradorTiro;
    GeradorInimigo geradorInimigo;
    Rectangle inimigoH;
    public int abates = 0;
    public int nivel = 0;

    public Colisao(Protagonista protagonista, Inimigo inimigo, GeradorTiro geradorTiro, GeradorInimigo geradorInimigo) {
        this.protagonista = protagonista;
        this.inimigo = inimigo;
        this.geradorTiro = geradorTiro;
        this.geradorInimigo = geradorInimigo;
    }

    public void colisaoBN() {
        inimigoH = new Rectangle(inimigo.inimigoX, inimigo.inimigoY, inimigo.larguraInimigo, inimigo.alturaInimigo);
        Rectangle tiro;

        for (int i = geradorTiro.listaTiro.size() - 1; i >= 0; i--) {
            BolaNegra bolaNegra;
            bolaNegra = geradorTiro.listaTiro.get(i);
            tiro = new Rectangle(bolaNegra.posxBN, bolaNegra.posyBN, bolaNegra.larguraBN, bolaNegra.alturaBN);


            for (int j = geradorInimigo.listaInimigo.size() - 1; j >= 0; j--) {
                Inimigo inimigo1 = geradorInimigo.listaInimigo.get(j);
                Rectangle inimigoHT = new  Rectangle(inimigo1.inimigoX,inimigo1.inimigoY,inimigo1.larguraInimigo,inimigo1.alturaInimigo);
                if (inimigoHT.intersects(tiro)){
                    geradorInimigo.listaInimigo.remove(j);
                    abates += 1;
                    geradorTiro.listaTiro.remove(i);
                    break;
                }
            }
        }
    }

            public void colisaoInimigo(){
                Rectangle prota = new Rectangle(protagonista.posx, protagonista.posy, protagonista.largura, protagonista.altura);

                for (int i = geradorInimigo.listaInimigo.size() - 1; i >= 0; i--) {
                    Inimigo exIn = geradorInimigo.listaInimigo.get(i);
                    inimigoH = new Rectangle(exIn.inimigoX, exIn.inimigoY, exIn.larguraInimigo, exIn.alturaInimigo);
                    if (inimigoH.intersects(prota)) {
                        protagonista.posx = 0;
                        protagonista.vidaProtagonista -=1;
                    }

                }
            }

        }


