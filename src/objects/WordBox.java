package objects;

import pt.iscte.poo.utils.Point2D;

public class WordBox extends Word {
    //Utiliza o construstor da classe mae(Word, que por sua vez tem como classe mae GameObject)
    public WordBox(Point2D p){
        super(p, "box", WordType.SUJEITO); //O tipo da palavra Box e SUJEITO, util para a formacao das regras
    }
}
