package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;


public class Baba extends GameObject implements Trigger{
    
    // criamos o atributo, para guardar a direcao do baba
    private String direction;

    // inicializamos o baba na posicao dada fazendo super(posicao) pois baba estende gameObject, para a direcao dada
    public Baba(Point2D position, String direction) {
        super(position);
        this.direction= direction;
    }

    // retorna baba- a direcao do baba para depois o imageGui conseguir aceder a imagem que queremos que apareca
    @Override
    public String getName() {
        return "baba-" + direction;
    }

    // camada onde queremos que seja desenhado o objeto
    @Override
    public int getLayer() {
        return 25;
    }

    // muda a direcao do baba consoante d direcao para onde vai
    public void setDirection (Direction d){
		this.direction= d.getLetter();
	}

    // retorna apenas baba para depois usarmos na comparacao de regras das words, caso necessario
    @Override 
    public String getNameWithoutTraco(){
        return "baba";
    }

}

