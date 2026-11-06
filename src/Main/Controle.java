package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Controle implements KeyListener {
    public boolean cima, baixo, esquerda, direita;
    public boolean ataqueCima,ataqueEsquerdo,ataqueDireito,ataqueBaixo;

    @Override
    public void keyTyped(KeyEvent e) {

    }


    @Override
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode() == KeyEvent.VK_W){
            cima = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
            baixo = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_D){
            direita = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_A){
            esquerda = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT){
            ataqueDireito = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_UP){
            ataqueCima = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN){
            ataqueBaixo = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            ataqueEsquerdo = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_W){
            cima = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_S){
            baixo = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_D){
            direita = false;
        }
        if(e.getKeyCode() == KeyEvent.VK_A){
            esquerda = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT){
            ataqueDireito = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_UP){
            ataqueCima = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN){
            ataqueBaixo = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            ataqueEsquerdo = false;
        }

    }
}


