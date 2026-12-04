package objects;
import pt.iscte.poo.utils.Point2D;

// porta fechada
public class ClosedDoor extends GameObject{

    // construtor da porta que chama o super pois e do tipo gameObject, iciando-lhe na posicao dada
    public ClosedDoor(Point2D pos){
        super(pos);
    }

    //retorna o nome da imagem da porta fechada
    @Override
    public String getName() {
        return "porta-fechada";
    }

    // retorna a camada onde o objeto vai ser desenhado
    @Override
    public int getLayer() {
        return 3;
    }

    // a porta e solida pois nao podemos passar por ela, apenas se o baba tiver a chave para abrir
    @Override 
    public boolean isSolid(){
        return true;
    }
    
}
