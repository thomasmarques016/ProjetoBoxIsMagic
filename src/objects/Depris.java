package objects;

import pt.iscte.poo.utils.Point2D;

public class Depris extends TemporaryEffect{

    //construtor que inicializa o objeto na posicao indicada e sempre com o parametro duracao da classe mae a 2, pois so queremos que apareca dois ticks 
    public Depris(Point2D position) {
        super(position, 2);
    }

    // retorna o nome da imagem do objeto
    @Override
    public String getName() {
        return "destrocos";
    }
    
}
