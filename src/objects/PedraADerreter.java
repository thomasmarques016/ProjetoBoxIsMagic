package objects;

import pt.iscte.poo.utils.Point2D;

public class PedraADerreter extends EfeitoTemporario{

    public PedraADerreter(Point2D position) {
        super(position, 4);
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
