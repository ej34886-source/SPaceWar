package Logica;

import Entidades.Inimigo;
import Entidades.Protagonista;
import Main.Controle;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class GeradorInimigo {
    public GeradorInimigo(Controle controle, Protagonista protagonista){
        this.controle = controle;
        this.protagonista = protagonista;
    }
    Controle controle;
    Protagonista protagonista;
    int delayResurgimento = 70;
    int gerenciador = 0;
    Random random = new Random();

    boolean nascer = true;

    ArrayList<Inimigo> listaInimigo = new ArrayList<>();

    public void nascimento(){
        gerenciador += 1;
        if (gerenciador == delayResurgimento ){
            int posxIN = 650;
            int posYIN = random.nextInt(460);
            Inimigo inimigo = new Inimigo(controle,protagonista);
            inimigo.inimigoX = posxIN;
            inimigo.inimigoY = posYIN;

            listaInimigo.add(inimigo);

            gerenciador = 0;
        }
    }


    public void desemharExercito(Graphics g){
        for (int i= 0;i<listaInimigo.size();i++ ){
            listaInimigo.get(i).SkinInimigo(g);
        }
    }

    public void moverExercito(){
        for (int i= 0;i < listaInimigo.size();i++ ){
            listaInimigo.get(i).moverInimigo();
        }
    }




}
