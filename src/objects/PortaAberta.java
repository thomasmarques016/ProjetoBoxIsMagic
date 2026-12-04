package objects;

import pt.iscte.poo.utils.Point2D;

public class PortaAberta extends GameObject{

    public PortaAberta(Point2D position) {
        super(position);
        
    }

    @Override
    public String getName() {
       return "porta-aberta";
    }

    @Override
    public int getLayer() {
        return 3;
    }
    
}
