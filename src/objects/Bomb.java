package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject implements Tickable{

    private static final int FUSE_TICKS = 10;
    private int ticksLeft;
    private boolean isActive;

    public Bomb(Point2D position){
        super(position);
        this.ticksLeft = FUSE_TICKS;
        this.isActive = false;
    }

    

    @Override 
    public String getName(){
        if(isActive()){
            if(getTicksLeft() > 4) return  "bomb-acesa";
            if(getTicksLeft() <=4 && getTicksLeft() > 1) return  "bomb-quase";
            else return "explosao";
        }
        return "bomb";
    }

    public boolean isActive(){
        return this.isActive;
    }

    public int getTicksLeft(){
        return this.ticksLeft;
    }

    @Override 
    public int getLayer(){
        return 3;
    }

    @Override
    public boolean isPushable(){
        return true;
    }

    @Override 
    public void tick(){
        if(this.isActive && this.ticksLeft > 0)
        this.ticksLeft--;
    }

    public boolean isGoingToExplode(){
        return this.isActive && this.ticksLeft == 0;
    }

    public void acender(){
        this.isActive = true;
    }
    
}
