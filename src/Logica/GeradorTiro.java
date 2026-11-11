package Logica;

import Entidades.BolaNegra;
import Entidades.Inimigo;
import Main.Controle;

import java.awt.*;
import java.util.ArrayList;

public class GeradorTiro {
    boolean jaAtirou = false;
    Controle controle;
    GeradorInimigo geradorInimigo;
    boolean balaAtiva;
    ArrayList<BolaNegra> listaTiro = new ArrayList<>();
    int posTy;
    int posTx;

    public GeradorTiro(Controle controle, GeradorInimigo geradorInimigo){
        this.controle = controle;
        this.geradorInimigo = geradorInimigo;
    }

    public void atirar(int posTx, int posTy) {
        if (controle.ataqueDireito && jaAtirou == false){
            balaAtiva = true;
            jaAtirou = true;

        } else {
            balaAtiva = false;
        }
        this.posTx = posTx;
        this.posTy = posTy;
        if (balaAtiva) {
            BolaNegra bolaNegra = new BolaNegra(posTx, posTy);
            listaTiro.add(bolaNegra);

        }


    }
    public void soltar(){
        if (!controle.ataqueDireito){
            jaAtirou = false;
        }
    }

    public void atualizar() {
        Rectangle exHT;
        for (int i = listaTiro.size() - 1; i >= 0; i--) {
            BolaNegra bolaNegra = listaTiro.get(i);
            if (bolaNegra.posxBN > 640) {
                listaTiro.remove(i);
            }else {
                bolaNegra.posxBN += bolaNegra.speedBN;
            }



        }
    }

    public void desenhar(Graphics g){
        for (int i= 0;i < listaTiro.size();i++){
            listaTiro.get(i).skinBN(g);
        }
    }



}