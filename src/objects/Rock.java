package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends GameObject {
    
    // inicializa a pedra na posicao dada
    public Rock(Point2D position) {
        super(position);
    }
    
    // retorna o nome da pedra para o imageGUI saber que imagem meter
    @Override
    public String getName() {
        return "rock";
    }

    //retorna a camada da pedra
    @Override
    public int getLayer() {
        return 3;
    }

    // reescrevemos o metodo isPushable() para dizer que a pedra e empurravel e intrasponivel
    @Override 
    public boolean isPushable(){
        return true;
    }
}
