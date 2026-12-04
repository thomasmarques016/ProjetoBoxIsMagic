package objects;

import pt.iscte.poo.utils.Point2D;

public class Flag extends GameObject {
    
    //Usa o construtor da classe mae(GameObject) atraves do super
    public Flag(Point2D position) {
        super(position);
    }
    
    // Retorna o nome da imagem da flag
    @Override
    public String getName() {
        return "flag";
    }


    //Retorna a camada em que a flag vai ser desenhada
    @Override
    public int getLayer() {
        return 3;
    }

    //Retorna se e um objeto empurravel
    @Override   //sobrepoe o metodo da classe mae
    public boolean isPushable(){ //pushable se for empurrada indiretamente(nao pelo baba)
        return true;
    }

    public void pushedByTrigger(){

    }

}
