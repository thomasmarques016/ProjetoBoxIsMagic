package objects;

import pt.iscte.poo.utils.Point2D;

public class PedraADerreter extends EfeitoTemporario{

    public PedraADerreter(Point2D position) {
        super(position, 2);
    }

    @Override
    public String getName() {
        return "pedra-derreter";
    }

    
}
