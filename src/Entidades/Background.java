package Entidades;

import java.awt.*;
import java.io.File;
import java.io.EOFException;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Background {

    Image background;
    public void desenharBackground(Graphics g){
        g.drawImage(background,0,0,640,460,null);
    }

    public Background(){
        try {
            background = ImageIO.read(new File("Sprites/BG.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
