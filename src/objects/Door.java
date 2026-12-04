package objects;
import pt.iscte.poo.utils.Point2D;

public class Door extends GameObject{

    public Door(Point2D pos){
        super(pos);
    }
    @Override
    public String getName() {
        return "porta-fechada";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
