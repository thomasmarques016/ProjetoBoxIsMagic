package objects;

import pt.iscte.poo.utils.Point2D;

public class DoorOpening extends EfeitoTemporario {

    // construtor do objeto efeito de porta a abrir durante dois segundos
    public DoorOpening(Point2D pos) {
        super(pos, 2);
    }

    // retorna o nome da imagem do efeito
    @Override
    public String getName() {
        return "porta-a-abrir";
    }
    
}
