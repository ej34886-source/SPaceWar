package Main;
import Entidades.Background;
import Entidades.BolaNegra;
import Entidades.Inimigo;
import Entidades.Protagonista;
import Logica.Colisao;
import org.w3c.dom.ls.LSOutput;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.security.Key;
import java.util.ArrayList;

public class Componentes extends JPanel implements ActionListener{
    Controle controle = new Controle();
    Protagonista protagonista = new Protagonista(controle);
    private Component component;
    BolaNegra bolaNegra = new BolaNegra(protagonista,controle,protagonista.posx,protagonista.posy);
    Inimigo inimigo =new Inimigo(controle,protagonista, bolaNegra);
    Colisao colisao = new Colisao(protagonista, inimigo, bolaNegra);
    Background background = new Background();
    ArrayList<BolaNegra> listaTiro = new ArrayList<>();
    private boolean balaAtiva;


    public void tiro(){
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







    public int vidaProtagonista, vidaInimigo;



    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        background.desenharBackground(g);
        inimigo.SkinInimigo(g);
        protagonista.skinProtagonista(g);
        for (int i = 0; i < listaTiro.size();i++){
            listaTiro.get(i).skinBN(g);
        }



    }




    Timer timer = new Timer(16,this);

    @Override
    public void actionPerformed(ActionEvent e) {
        protagonista.mover();
        inimigo.moverInimigo();
        colisao.colisaoBN();
        tiro();



        repaint();
    }
}
