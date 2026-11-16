package Main;

import Entidades.Protagonista;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GameOver extends JPanel {
    Protagonista protagonista;
    CardLayout cardLayout;
    Image gameOverI;
    JPanel painelTela = new JPanel();

    public GameOver(Protagonista protagonista, CardLayout cardLayout, JPanel painelTela) {
        this.protagonista = protagonista;
        this.cardLayout = cardLayout;
        this.painelTela = painelTela;


        try {
            gameOverI = ImageIO.read(new File("Sprites/gameover.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void paintComponent(Graphics g) {
        if (protagonista.vidaProtagonista <= 0) {
            g.drawImage(gameOverI,0,0,640,460,null);

        }
    }

    public void mostrarTela(){
        if (protagonista.vidaProtagonista <=0){
            cardLayout.show(painelTela , "GameOver");

        }
    }

}