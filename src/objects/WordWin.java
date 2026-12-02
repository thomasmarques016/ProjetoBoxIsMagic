package objects;

import pt.iscte.poo.utils.Point2D;

public class WordWin extends Word{
    //Utiliza o construstor da classe mae(Word, que por sua vez tem como classe mae GameObject)
    public WordWin(Point2D p){
        super(p, "win", WordType.PROPRIEDADE);  //O tipo da palavra Win e PROPRIEDADE, util para a formacao das regras
    }
    
}
