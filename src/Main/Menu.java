package Main;

import javax.swing.*;
import java.awt.*;

public class Menu extends JPanel{
    private CardLayout cl;
    private JPanel container;
    public Menu(CardLayout cardLayout,JPanel jPanel){
        this.cl  = cardLayout;
        this.container = jPanel;

        setLayout(new GridLayout());
        JButton button = new JButton("Jogar");
        JButton button1 = new JButton("Exit");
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
