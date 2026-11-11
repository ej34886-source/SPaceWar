package Entidades;

import Main.Controle;

import java.awt.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;

public class BolaNegra {
    public int posxBN , posyBN, speedBN = 15;
    public int larguraBN = 10, alturaBN = 10;

    Controle controle;
    Protagonista protagonista;
    static Image tiro;
    static {
        try {
            tiro = ImageIO.read(new File("Sprites/tirop.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public BolaNegra( int posxBN, int posyBN) {
        this.posxBN = posxBN;
        this.posyBN = posyBN;

    }

    public void skinBN(Graphics g){
        g.drawImage(tiro,posxBN,posyBN,larguraBN,alturaBN,null);

    }
}
