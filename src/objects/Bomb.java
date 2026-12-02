package objects;

import pt.iscte.poo.utils.Point2D;

//Implementa tickable uma vez que e um objeto cujo o comportamento e definido pelos ticks
public class Bomb extends GameObject implements Tickable{

    private static final int FUSE_TICKS = 10; //tempo que a bomba demora a explodir
    private int ticksLeft; //quantos ticks faltam para explodir
    private boolean isActive; //retorna se a bomba estiver ativa

    //Usa o construtor da classe mae(GameObject) atraves do super
    public Bomb(Point2D position){
        super(position);
        this.ticksLeft = FUSE_TICKS;  //define que os ticks que faltam sao 10
        this.isActive = false;        //comeca inativa
    }

    
    /*
    Retorna o nome da imagem da bomba, que varia conforme o seu estado,
    isto é, conforme o tempo que falta para explodir se estiver ativa.
    Se não estiver ativa devolve a bomba normal
    */
    @Override 
    public String getName(){
        if(isActive()){
            if(getTicksLeft() > 4) return  "bomb-acesa";
            if(getTicksLeft() <=4 && getTicksLeft() > 1) return  "bomb-quase";
            else return "explosao";
        }
        return "bomb";
    }

    //Retorna se a bomba estiver acesa
    public boolean isActive(){
        return this.isActive;
    }

    //Retorna quantos ticks restantes até à bomba explodir
    public int getTicksLeft(){
        return this.ticksLeft;
    }

    //Retorna a camada em que a bomba vai ser desenhada
    @Override 
    public int getLayer(){
        return 3;
    }

    //Retorna se e um objeto empurravel
    @Override    //sobrepoe o metodo da classe mae, uma vez que em geral os objetos nao sao moveis
    public boolean isPushable(){
        return true;
    }

    //Quando a bomba esta ativa e os ticks restantes sao maiores do que zero decrementa os ticks que faltam
    @Override 
    public void tick(){
        if(this.isActive && this.ticksLeft > 0)
        this.ticksLeft--;
    }

    /*
    Retorna se a bomba se e suposto explodir a bomba.
    Se esta ativa e os ticks ja chegaram a zero,
    temos de informar a room que a bomba tem de explodir.
    */ 
    public boolean isGoingToExplode(){
        return this.isActive && this.ticksLeft == 0;
    }

    //Ativa a bomba
    public void acender(){
        this.isActive = true;
    }
    
}
