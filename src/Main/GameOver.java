package Main;

import Entidades.Protagonista;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class GameOver {
    Protagonista protagonista;
    Image gameOver;
    public GameOver(Protagonista protagonista) {
        this.protagonista = protagonista;

        try {
            gameOver = ImageIO.read(new File("Sprites/gameover.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void desenharGameOver(Graphics g) {
        if (protagonista.vidaProtagonista <= 0) {
            g.drawImage(gameOver,0,0,640,460,null);

        }
    }
}