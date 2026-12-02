package objects;

import pt.iscte.poo.utils.Point2D;

public class BombQuase extends EfeitoTemporario{

    public BombQuase(Point2D pos){
        super(pos, 4);
    }

    @Override
    public String getName() {
        return "bomb-quase";
    }
    
}
