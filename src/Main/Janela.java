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

        Menu menu = new Menu(cardLayout,painelTela);
        Componentes jogo = new Componentes();





        painelTela.add(menu,"MENU");
        painelTela.add(jogo,"JOGO");



        janela.setTitle("DarkWizard");
        janela.setSize(640,460);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);
        Protagonista protagonista = new Protagonista(jogo.controle);




        janela.addKeyListener(jogo.controle);
        janela.setFocusable(true);
        jogo.timer.start();
        janela.add(painelTela);


        janela.setVisible(true);
    }
}
