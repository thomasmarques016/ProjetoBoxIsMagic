package objects;

import pt.iscte.poo.utils.Point2D;

public class Debris extends TemporaryEffect{

    //construtor que inicializa o objeto na posicao indicada e sempre com o parametro duracao da classe mae a 2, pois so queremos que apareca dois ticks 
    public Debris(Point2D position) {
        super(position, 2);
    }

    // retorna o nome da imagem do objeto
    @Override
    public String getName() {
        return "destrocos";
    }
    
}
