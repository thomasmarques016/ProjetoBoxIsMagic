package objects;

import pt.iscte.poo.utils.Point2D;

public class Key extends GameObject{

    public Key(Point2D pos) {
        super(pos);
    }

    @Override
    public String getName() {
        return "key";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
