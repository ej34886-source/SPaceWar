package Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Menu extends JPanel{
    private CardLayout cl;
    private JPanel container;
    Image jogar;
    Image sair;
    public Menu(CardLayout cardLayout,JPanel jPanel){
        this.cl  = cardLayout;
        this.container = jPanel;

        try {
            jogar = ImageIO.read(new File("Sprites/jogar1.png"));
            sair = ImageIO.read(new File("Sprites/sair.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Image imageAjustadaJogar = jogar.getScaledInstance(335,460,Image.SCALE_SMOOTH);
        Image imageAjustadaSair = sair.getScaledInstance(330,460,Image.SCALE_SMOOTH);

        setLayout(new GridLayout());
        JButton button = new JButton("Jogar", new ImageIcon(imageAjustadaJogar));
        JButton button1 = new JButton("Exit", new ImageIcon(imageAjustadaSair));
        button1.addActionListener(e -> {
            System.exit(0);

        });
        button.addActionListener(e -> {
            cl.show(container, "JOGO");

        });
        add(button);
        add(button1);

    }

}