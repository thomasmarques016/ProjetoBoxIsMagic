package objects;

import pt.iscte.poo.utils.Point2D;

public class PedraADerreter extends GameObject{

    public PedraADerreter(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "pedra-derreter";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
