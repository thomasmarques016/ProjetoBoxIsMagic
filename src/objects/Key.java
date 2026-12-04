package objects;

import pt.iscte.poo.utils.Point2D;

// chave em si
public class Key extends GameObject{

    // construtor que inicializa a chave na posicao dada chamando o super, ja que a chave e um gameObject
    public Key(Point2D pos) {
        super(pos);
    }

    // retorna o nome da imagem da chave
    @Override
    public String getName() {
        return "chave";
    }

    //retorna. camada da chave
    @Override
    public int getLayer() {
        return 3;
    }

    // a chave so nao pode ser empurada pelo baba, quando baba toca a chave desaparece
    @Override
    public boolean isPushable(){
        return true;
    }
    
}
