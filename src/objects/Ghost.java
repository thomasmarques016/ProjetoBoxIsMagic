package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends GameObject{

    private String direction; //Atributo que guarda a direcao do ghost

    //Utiliza o construtor da classe mae(GameObject) atraves do super
    public Ghost(Point2D position, String direction) {
        super(position);
        this.direction = direction; //define a direcao
    }

    //Retorna o nome da imagem do ghost
    @Override
    public String getName() {
        return "ghost-" + direction;
    }

    //Retorna a camada em que o ghost vai ser desenhado
    @Override
    public int getLayer() {
        return 25;
    }

    //Redefine a direcao do ghost
    public void setDirection (Direction d){
		this.direction= d.getLetter();
	}

    /*Retorna o nome sem a direcao.
      Esta funcao e util para as regras que estao a ser aplicadas no mapa
    */
    @Override 
    public String getNameWithoutTraco(){
        return "ghost";
    }
    
}
