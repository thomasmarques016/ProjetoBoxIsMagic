package objects;

import pt.iscte.poo.utils.Point2D;

public class PedraADerreter extends EfeitoTemporario{

    //Usa o construtor da classe mae(EfeitoTemporario, que por sua vez tem como classe mae GameObject), atraves do super
    public PedraADerreter(Point2D position) {
        super(position, 2); //o efeito vai durar 2 ticks(1s)
    }

    //Retorna o nome da imagem da pedra a derreter
    @Override
    public String getName() {
        return "pedra-derreter";
    }

    
}
