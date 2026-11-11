package Main;
import Entidades.Background;
import Entidades.BolaNegra;
import Entidades.Inimigo;
import Entidades.Protagonista;
import Logica.Colisao;
import Logica.GeradorInimigo;
import Logica.GeradorTiro;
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
    Inimigo inimigo =new Inimigo(controle,protagonista);
    GeradorInimigo geradorInimigo = new GeradorInimigo(controle, protagonista);
    GeradorTiro geradorTiro = new GeradorTiro(controle,geradorInimigo);
    Colisao colisao = new Colisao(protagonista, inimigo, geradorTiro, geradorInimigo);


    Background background = new Background();

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        background.desenharBackground(g);
        protagonista.skinProtagonista(g);
        geradorTiro.desenhar(g);
        geradorInimigo.desemharExercito(g);
        geradorInimigo.nascimento();
        geradorInimigo.moverExercito();
        colisao.colisaoBN();
        colisao.colisaoInimigo();
        g.setColor(Color.white);
        g.drawString(String.valueOf("VIDA: "+protagonista.vidaProtagonista+"/3"),1,10);


    }




    Timer timer = new Timer(16,this);

    @Override
    public void actionPerformed(ActionEvent e) {
        protagonista.mover();
        inimigo.moverInimigo();
        geradorTiro.atirar(protagonista.posx+20,protagonista.posy+15);
        geradorTiro.soltar();
        geradorTiro.atualizar();
        colisao.colisaoBN();




        repaint();
    }
}
