package objects;

import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameObject {

    //Usa o construtor da classe mae(GameObject) atraves do super
    public Dirt(Point2D position) {
        super(position);
    }
    
    // Retorna o nome da imagem do dirt
    @Override
    public String getName() {
        return "dirt";
    }


    //Retorna a camada em que o dirt vai ser desenhado
    @Override
    public int getLayer() {
        return 0;
    }

}
