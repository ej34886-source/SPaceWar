package Main;
import Entidades.BolaNegra;
import Entidades.Protagonista;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Janela {
    public static void main(String[] args) {
        JFrame janela = new JFrame();
        CardLayout cardLayout = new CardLayout();
        JPanel painelTela = new JPanel(cardLayout);
        Controle controle = new Controle();
        Protagonista protagonista = new Protagonista(controle);

        Menu menu = new Menu(cardLayout,painelTela);
        Componentes jogo = new Componentes();
        GameOver gameOver = new GameOver(protagonista, cardLayout, painelTela);

        painelTela.add(menu,"MENU");
        painelTela.add(jogo,"JOGO");
        painelTela.add(gameOver ,"GameOver");

        janela.setTitle("DarkWizard");
        janela.setSize(640,460);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);

        janela.addKeyListener(jogo.controle);
        janela.setFocusable(true);
        jogo.timer.start();
        janela.add(painelTela);
        janela.setVisible(true);
    }
}
