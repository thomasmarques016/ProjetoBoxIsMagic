package objects;

import pt.iscte.poo.utils.Point2D;

public class Key extends GameObject{

    public Key(Point2D pos) {
        super(pos);
    }

    @Override
    public String getName() {
        return "chave";
    }

    @Override
    public int getLayer() {
        return 3;
    }

    @Override
    public boolean isPushable(){
        return true;
    }
    
}
