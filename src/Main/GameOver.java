package Main;

import Entidades.Protagonista;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GameOver extends JPanel {
    Protagonista protagonista;
    Image gameOverI;
    public GameOver(Protagonista protagonista) {
        this.protagonista = protagonista;



        try {
            gameOverI = ImageIO.read(new File("Sprites/gameover1.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void desenharGameOver(Graphics g) {
        if (protagonista.vidaProtagonista <= 0) {
            g.drawImage(gameOverI,0,0,640,460,null);

        }
    }



}