package objects;

import pt.iscte.poo.utils.Point2D;

public class KeyIcon extends GameObject{

    // cria o icone sempre na casa do canto superior esquerdo
    public KeyIcon() {
        super(new Point2D(0, 0));
    }

    // retorna o nome da imagem para depois ser desenhada na janela
    @Override
    public String getName() {
        return "chave-icone";
    }

    // camada do icon
    @Override
    public int getLayer() {
        return 100;
    }
    
}
