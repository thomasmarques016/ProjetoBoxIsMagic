package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends GameObject{
    
    // inicializa a parede partida na posicao dada com o super pois estende a classe gameObject
    public CrackedWall(Point2D position) {
        super(position);
    }
    
    // retorna o nome do objeto neste caso cracked-wall
    @Override
    public String getName() {
        return "cracked-wall";
    }

    // retorna a camada do objeto em causa para depois ser desenhado
    @Override
    public int getLayer() {
        return 2;
    }

}
