package objects;

import pt.iscte.poo.utils.Point2D;

// criamos uma classe para mostrar as transicoes dos objetos
public abstract class EfeitoTemporario extends GameObject implements Tickable  { 
    private int ticksLeft;

    // construtor que inicializa a posicao do objeto "efeito"
    public EfeitoTemporario(Point2D position, int duracao) { 
        super(position);
        this.ticksLeft = duracao;
    }

    public int getTicksLeft(){
        return this.ticksLeft;
    }
    
    @Override
    public void tick(){
        if(getTicksLeft()>0){
            ticksLeft--;
        }
    }

    public boolean acabou(){
        return getTicksLeft()==0;
    }

    @Override 
    public int getLayer(){
        return 30;
    }
}
