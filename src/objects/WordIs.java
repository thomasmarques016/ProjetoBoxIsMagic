package objects;

import pt.iscte.poo.utils.Point2D;

public class WordIs extends Word {
    //Utiliza o construstor da classe mae(Word, que por sua vez tem como classe mae GameObject)
    public WordIs(Point2D p){
        super(p, "is", WordType.VERBO); //O tipo da palavra Is e VERBO, util para a formacao das regras
    }
}
