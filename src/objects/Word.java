package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class Word extends GameObject{
    
    private String word;   // "box", "is", "win", "move" ou "stop"
    private WordType tipo; // vem da enumeracao

    //inicializamos a palavra na posicao indicada
    //definimos a "word" do objeto Word com a string dada pelo parametro word, como tambem o tipo da Word
    public Word(Point2D position, String word, WordType tipo) {
        super(position); 
        this.word = word;
        this.tipo = tipo;
    }
    
    // retorna a String "word" do objeto Word
    public String getWord() {
        return word;
    }

    // Todas as palavras tem imagem "word-<texto>"
    @Override
    public String getName() {
        return "word-" + word;
    }

    // todas as palavras tem a mesma camada
    @Override
    public int getLayer() {
        return 3;
    }

    // todas as palavras sao empurraveis
    @Override
    public boolean isPushable(){
        return true;
    }

    // retorna o tipo do objeto Word
    public WordType tipo(){
        return this.tipo;
    } 

    // retorna apenas a String "word" ( a palavra em si) do objeto Word
    @Override 
    public String getNameWithoutTraco(){
        return getWord();
    }
}
