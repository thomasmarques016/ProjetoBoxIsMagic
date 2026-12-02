package objects;

import pt.iscte.poo.utils.Point2D;

public class Acid extends GameObject{

    //Construtor do acid, usa o construtor da classe mae(GameObject) atraves do super
    public Acid(Point2D position) {
        super(position);
    }

    //Retorna o nome da imagem do acid
    @Override
    public String getName() {
        return "acid";
    }

    //Retorna a camada em que o acid vai ser desenhado
    @Override
    public int getLayer() {
        return 3;
    }

    //Retorna se e um objeto empurravel, no caso do acid sim
    @Override //sobrepoe o metodo da classe mae, uma vez que em geral os objetos nao sao moveis
    public boolean isPushable(){
        return true;
    }
    
}
