package objects;
import pt.iscte.poo.utils.Point2D;

public class Door extends GameObject{

    public Door(Point2D pos){
        super(pos);
    }
    @Override
    public String getName() {
        return "door";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
