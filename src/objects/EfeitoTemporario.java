package objects;

import pt.iscte.poo.utils.Point2D;

// criamos uma classe para mostrar as transicoes dos objetos
public abstract class EfeitoTemporario extends GameObject implements Tickable  { 
    private int ticksLeft;

    // construtor que inicializa a posicao do objeto "efeito" e o ticksLeft com a duracao que lhe e dado atraves dos parametros
    public EfeitoTemporario(Point2D position, int duracao) { 
        super(position);
        this.ticksLeft = duracao;
    }


    // numero de ticks que ainda faltam para o objeto "efeito" deixar de existir
    public int getTicksLeft(){
        return this.ticksLeft;
    }

    // fazemos override para ter a certeza que o nome do metodo esta bem escrito
    // metodo que decrementa o numero de ticks
    @Override
    public void tickTickable(){
        if(getTicksLeft()>0){
            ticksLeft--;
        }
    }

    // metodo que verifica se o tempo do efeito ja acabou e deve desaparecer
    public boolean acabou(){
        return getTicksLeft()==0;
    }

    // retorna a camada onde mostrar o objeto
    @Override 
    public int getLayer(){
        return 30;
    }
}
