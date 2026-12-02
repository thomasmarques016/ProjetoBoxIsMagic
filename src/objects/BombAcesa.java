package objects;

import pt.iscte.poo.utils.Point2D;

public class BombAcesa extends EfeitoTemporario {
    
    public BombAcesa(Point2D pos){
        super(pos,6);
    }
    

    @Override
    public String getName() {
        return "bomb-acesa";
    }
}
