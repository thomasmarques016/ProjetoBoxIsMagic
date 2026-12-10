package objects;

import pt.iscte.poo.utils.Point2D;

public class Portal extends GameObject{

    public Portal(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "hole";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
