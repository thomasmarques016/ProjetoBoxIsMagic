package objects;

import pt.iscte.poo.utils.Point2D;

public class OpenedDoor extends GameObject{

    // construtor da porta que chama o super pois e do tipo gameObject, iciando-lhe na posicao dada
    public OpenedDoor(Point2D position) {
        super(position);
        
    }

    //retorna o nome da imagem da porta aberta
    @Override
    public String getName() {
       return "porta-aberta";
    }

    // retorna a camada onde o objeto vai ser desenhado
    @Override
    public int getLayer() {
        return 3;
    }
    
}
