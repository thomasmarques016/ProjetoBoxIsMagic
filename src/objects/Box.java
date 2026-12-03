package objects;

import pt.iscte.poo.utils.Point2D;

public class Box extends GameObject {

    // definimos o atributo boolean para sabermos se a caixa esta presa no buraco
    private boolean isStuck = false;

    // construtor com super pois estende gameObject, inicializa box na posicao dada
    public Box(Point2D position) {
        super(position);
    }
    
    // retorna o nome do objeto
    @Override
    public String getName() {
        return "box";
    }

    // retorna a camada da caixa
    @Override
    public int getLayer() {
        return 3;
    }

    // retorna verdadeiro ou falso consoante a caixa estar presa ou nao
    @Override
    public boolean isStuck(){
        return this.isStuck;
    }

    // dizemos que a caixa passou a estar presa caso caia para o buraco
    public void fallInHoleBox(){
        this.isStuck = true;
    }
    
}
