package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends GameObject {

    //Utiliza o construtor da classe mae(GameObject) atraves do super
    public Hole(Point2D position) {
        super(position);
    }
    

    //Retorna o nome da imagem do hole
    @Override
    public String getName() {
        return "hole";
    }


    //Retorna a camada onde o hole vai ser desenhado
    @Override
    public int getLayer() {
        return 1;
    }



}
