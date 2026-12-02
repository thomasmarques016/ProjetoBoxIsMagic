package objects;

import pt.iscte.poo.utils.Point2D;

public class WordStop extends Word{ 
    //Utiliza o construstor da classe mae(Word, que por sua vez tem como classe mae GameObject)
    public WordStop(Point2D p){
        super(p, "stop", WordType.PROPRIEDADE);  //O tipo da palavra Stop e PROPRIEDADE, util para a formacao das regras
    }

}
