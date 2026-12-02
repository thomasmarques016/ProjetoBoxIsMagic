package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends Word{
    //Utiliza o construstor da classe mae(Word, que por sua vez tem como classe mae GameObject)
    public WordMove(Point2D p) {
        super(p, "move", WordType.PROPRIEDADE);  //O tipo da palavra Move e PROPRIEDADE, util para a formacao das regras
    }
}
