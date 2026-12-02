package objects;

import pt.iscte.poo.utils.Point2D;

public class Destrocos extends EfeitoTemporario{

    public Destrocos(Point2D position) {
        super(position, 2);
    }

    @Override
    public String getName() {
        return "destrocos";
    }
    
}
