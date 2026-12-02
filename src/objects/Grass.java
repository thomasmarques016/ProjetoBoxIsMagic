package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends GameObject{

    //Usa o construtor da classe mae(GameObject) atraves do super
    public Grass(Point2D position) {
        super(position);
    }
    

    //Retorna o nome da imagem da grass
    @Override
    public String getName() {
        return "grass";
    }


    //Retorna a camada em que a grass vai ser desenhada
    @Override
    public int getLayer() {
        return 1;
    }

}
