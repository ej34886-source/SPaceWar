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

public class Componentes extends JPanel implements ActionListener{
    Controle controle = new Controle();
    Protagonista protagonista = new Protagonista(controle);
    BolaNegra bolaNegra = new BolaNegra(protagonista,controle);
    Inimigo inimigo =new Inimigo(controle,protagonista, bolaNegra);
    Colisao colisao = new Colisao(protagonista, inimigo, bolaNegra);
    Background background = new Background();




    public int vidaProtagonista, vidaInimigo;



    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        background.desenharBackground(g);
        inimigo.SkinInimigo(g);
        protagonista.skinProtagonista(g);
        bolaNegra.skinBN(g);

    }



    Timer timer = new Timer(16,this);

    @Override
    public void actionPerformed(ActionEvent e) {
        protagonista.mover();
        inimigo.moverInimigo();
        bolaNegra.ataqueBN();
        colisao.colisaoBN();


        repaint();
    }
}
