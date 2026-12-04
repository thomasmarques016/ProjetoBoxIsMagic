package objects;

import pt.iscte.poo.utils.Point2D;

public class PortaAAbrir extends EfeitoTemporario {

    public PortaAAbrir(Point2D pos, int duracao) {
        super(pos, 2);
    }

    @Override
    public String getName() {
        return "porta-a-abrir";
    }
    
}
