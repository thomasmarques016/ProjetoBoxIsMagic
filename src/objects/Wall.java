package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends GameObject {

    //Construtor da wall, usa o construtor da classe mae(GameObject) atraves do super
    public Wall(Point2D position){
        super(position);
    }

    //Retorna o nome da imagem da wall
    @Override 
    public String getName(){
        return "wall";
    }

    //Retorna a camada em que a wall vai ser desenhada
    @Override 
    public int getLayer() {
        return 2;
    }

    /*
    Retorna se um objeto e solido, ou seja, nao e transponivel
    Este metodo sobrepoe o metodo da classe GameObject(classe mae), uma vez que nao e transponivel nem empurravel
    */
    @Override 
    public boolean isSolid(){
        return true;
    }
}
