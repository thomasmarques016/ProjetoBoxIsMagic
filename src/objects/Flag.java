package objects;

import pt.iscte.poo.utils.Point2D;

public class Flag extends GameObject {
    
    //Usa o construtor da classe mae(GameObject) atraves do super
    public Flag(Point2D position) {
        super(position);
    }
    

    @Override
    public String getName() {
        return "flag";
    }


    @Override
    public int getLayer() {
        return 3;
    }

    @Override 
    public boolean isPushable(){ //pushable se for empurrada indiretamente(nao pelo baba)
        return true;
    }

}
