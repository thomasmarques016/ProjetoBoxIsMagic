package objects;


import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class GameObject implements ImageTile{

    // atributo que guarda a posicao do objeto
    private Point2D position;

    // inicializa o objeto na posicao indicada
    public GameObject(Point2D position){
        this.position = position;
    }

    // retorna a posicao do objeto
    @Override
    public Point2D getPosition(){
        return this.position;
    }

    // define a posicao do consoante o que foi dado no parametro
    public void setPosition(Point2D p){
        this.position = p;
    }

    // metodo abstrato que vem da classe ImageTile por heranca, e abstrata pois so pode ser definida no proprio objeto
    @Override 
    public abstract String getName();

    // metodo abstrato que vem da classe ImageTile por heranca, e abstrata pois so pode ser definida no proprio objeto
    @Override 
    public abstract int getLayer();

    // por defeito assumimos que nunhum objeto e solido, sao todos transponiveis ( a wall reescreve para true) e qnd sao empurraveis passam a ser intransponiveis
    public boolean isSolid(){
        return false;
    }

    // por defeito assumimos que nenhum objeto e empuravel
    public boolean isPushable(){
        return false;
    }

    // por defeito retorna o getName normal, mas reescrevemos no metodos onde getName retorna algo mais
    public String getNameWithoutTraco(){
        return getName();
    }

    // por defeito nenhum objeto esta preso
    public boolean isStuck(){
        return false;
    }

}
