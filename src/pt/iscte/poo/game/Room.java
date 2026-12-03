package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import objects.Acid;
import objects.Baba;
import objects.Bomb;
import objects.Box;
import objects.CrackedWall;
import objects.Destrocos;
import objects.Dirt;
import objects.EfeitoTemporario;
import objects.Flag;
import objects.GameObject;
import objects.Ghost;
import objects.Grass;
import objects.Hole;
import objects.PedraADerreter;
import objects.Rock;
import objects.Tickable;
import objects.Trigger;
import objects.Wall;
import objects.Word;
import objects.WordBox;
import objects.WordIs;
import objects.WordWin;
import objects.WordMove;
import objects.WordStop;
import objects.WordType;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Room {

    private List<GameObject> objects; //mudamos de ImageTile para GameOject para nao ter que estar constantemente a converter
    private String roomName;
    private Baba player;
    private Set<String> rules = new HashSet<>(); //adicionamos para as rules ativas. E um set para nao haver regras repetidas
    private List<Hole> holes = new ArrayList<>(); //lista de todos os buracos do mapa

    private boolean playerIsAlive = true;  //guarda se o player esta vivo ou nao
    private int x; // numero de colunas
    private int y; // numero de linhas

    //Construtor da room, cria a lista de objetos vazia
    public Room() {
        objects = new ArrayList<>();
    }

    //Atribui um nome a sala passado como parametro
    private void setName(String name) {
        roomName = name;
    }

    //Retorna o nome da sala 
    public String getName() {
        return roomName;
    }

    //Adiciona um objeto a lista de objetos da sala 
    public void addObject(ImageTile obj) { 
        objects.add((GameObject)obj);
    }

    //Retorna a lista de objetos
    public List<GameObject> getObjects() {
        return objects;
    }

    public static Room readRoom(File f) {
        Room r = new Room(); // cria uma sala vazia
        r.setName(f.getName()); // definimos o nome da sala igual ao nome do ficheiro que recebemos
        try (Scanner sc = new Scanner(f)) { // try-with-resources, o Scanner fecha-se sozinho no fim, usamos isto para caso seja lancada uma excecao o scanner seja fechado na mesma
        int cols = 0; //inicializamos o x/colunas a 0
        int rows = 0; // inicializados o y/linhas a 0

        //ler dimensoes
        if(sc.hasNextLine()){ // se o ficheiro nao for vazio
            String [] dim = sc.nextLine().split(",", 2); // dividimos a linha por virgula, com no maximo duas partes e guardamos num array de string para as guardar as dimensoes do mapa
            cols = Integer.parseInt(dim[0].trim()); // definimos o numero de colunas como o conteudo que esta na primeira posicao do array, passado para inteiro
            rows = Integer.parseInt(dim[1].trim()); // definimos o numero de linhas como o conteudo que esta na segunda posicao do array, passado para inteiro
            r.x=cols; // atribuimos o numero de colunas ao atributo x
            r.y=rows; // atribuimos o numero de linhas ao atributo y
        }
        
        // ler os elementos do mapa ('X' - Wall, 'x' - CrackedWall, 'H' - Hole, 'g' - Grass, ' ' (espaco vazio)- Dirt )
        for(int i = 0; i < rows; i++){  // percorre todas as linhas do mapa de acordo com as dimensoes lidas anteriormente
        
                String linha = sc.nextLine(); // vai ate a ultima linha indicada na primeira linha do ficheiro
                if(linha.isEmpty()){ //se chegar a linha vazia antes de acabar as linhas da dimensao do mapa (o empty nao apanha os espacos)
                    throw new IllegalArgumentException("Mapa incompleto: faltam linhas");
                }
               
                for (int j = 0; j< cols; j++){  // percorre todas as colunas do mapa de acordo com as dimensoes lidas anteriormente
                    Point2D posicao = new Point2D(j, i); // no enunciado ta que x e a coluna e o y e a linha
                    r.addObject(new Dirt(posicao)); // vamos por chao em tudo
                    char c = (j < linha.length()) ? linha.charAt(j) : ' '; // se o j for menor que tamanho da linha dizemos que c e o conteudo da linha na posicao j se nao c e vazio
                    if(c=='X') r.addObject(new Wall(posicao));  
                    else if(c=='x') r.addObject(new CrackedWall(posicao));
                    else if(c=='H') r.addObject(new Hole(posicao));
                    else if(c=='g')r.addObject(new Grass(posicao));
                    else continue; // se nao for nada disse ignora

                }
            }
        
        // criar os objetos
        while(sc.hasNextLine()){ // enquanto houver proxima linha
        String linha = sc.nextLine().trim(); // linha e igual a proxima linha
        if(linha.isEmpty()) continue; // se for vazia continua (ignora)
        String [] comp = linha.split(","); // se nao, dividimos a linha por virgulas e adicionamos cada componente no array de string comp

        try{ // vamos fazer um try-catch para verificar se a posicao do objeto esta dentro das dimensoes do mapa, se a passagem de string para inteiro e valida, e se a posicao do array a que estamos a aceder existe
            Point2D posicao = new Point2D(Integer.parseInt(comp[1]), Integer.parseInt(comp[2])); //criamos a posicao em que o objeto vai estar o objeto

            //temos que dar catch no construtor do GameEngine
            if(r.isOutOfBounds(posicao)){ //Vamos verificar se a nova posicao esta nas dimensoes do mapa 
                throw new IllegalArgumentException("A posicao do objeto nao pode ser fora das dimensoes do mapa"); //se nao estiver lancamos excecao
            }

            GameObject obj = createObject(comp[0], posicao, comp); //vamos chamar a funcao createObject para o objeto, passando o nome, a posicao e o array comp para usar-mos nos objetos que contem direcao
            r.addObject(obj); //adcionamos o objeto a lista de objetos, chamando a funcao addObject
            if(obj instanceof Baba){ //se o objeto for o baba
                r.player = (Baba) obj; //igualamos o atributo player ao baba
            }

        }
        catch(IllegalArgumentException | IndexOutOfBoundsException e){ //apanhamos as excecoes que possam ter sido lancadas na criacao do objeto
            throw new IllegalArgumentException("Erro na criacao de algum objeto"); //lancamos uma excecao, que vai ser tratada pelo GameEngine
        }
        }
        }
        catch(FileNotFoundException e){ //caso o ficheiro nao exista ou nao possa ser acedido
            throw new IllegalArgumentException("Nao foi possivel carregar o nivel");
        }
        if(r.getPlayer() == null){ //se nao existir nenhum player nao faz sentido iniciar o jogo, logo lancamos uma excecao
            throw new IllegalArgumentException("Nao foi possivel iniciar o jogo, ja que nao existe nenhum player");
        }
        r.createHoles(); // cria a lista com os buracos existentes no mapa
        r.updateRules(); // carrega as regras, podem ja estar regras formadas sem nenhum movimento
        return r; // retorna a sala
    }

    private static GameObject createObject(String name, Point2D pos, String[] comp){
        switch (name) {
            case "baba":
                String c = comp[3];
                if(!c.equals("l") && !c.equals("r") && !c.equals("u") && !c.equals("d")){
                    throw new IllegalArgumentException("A direcao do baba e invalida");
                }     
                return new Baba(pos, comp[3]);
            case "ghost": 
                String x = comp[3];
                if(!x.equals("l") && !x.equals("r") && !x.equals("u") && !x.equals("d")){
                    throw new IllegalArgumentException("A direcao do ghost e invalida");
                }    
                return new Ghost(pos, comp[3]);
            case "rock":     return new Rock(pos);
            case "bomb":     return new Bomb(pos);
            case "box":      return new Box(pos);
            case "flag":     return new Flag(pos);
            case "wordBox":  return new WordBox(pos);
            case "wordIs":   return new WordIs(pos);
            case "wordWin":  return new WordWin(pos);
            case "wordMove": return new WordMove(pos);
            case "wordStop": return new WordStop(pos);
            case "acid" : return new Acid(pos);
        
            default:
                throw new IllegalArgumentException("Objeto desconhecido: " + name);
        }
    }

    public int getX(){ // dimensao da sala
        return this.x;
    }

    public int getY(){ // dimensao da sala
         return this.y;
    }
    
    public Baba getPlayer() {
        return player;
    }



    public boolean move(Direction d) {
        boolean andou = false;
        Baba baba = getPlayer(); //vai buscar o player
        baba.setDirection(d); //vira o baba para a direcao para onde o mesmo vai andar
        Direction opp = d.opposite();
        if(moveObject(baba, d)){
            andou = true; //comeca o movimento recursivo do Baba(vai empurar objetos pushable) para direcao 
            for(Ghost g: getGhosts()){
                moveGhost(g, opp);
            }
        }
        updateRules(); //apos cada movimento, verifica todas as regras da sala
        return andou;
    }

    private List<Ghost> getGhosts(){
        List<Ghost> ghosts = new ArrayList<>();
        for(GameObject o: objects){
            if(o instanceof Ghost){
                ghosts.add((Ghost) o);
            }
        }
        return ghosts;
    }

    private void moveGhost(Ghost g ,Direction d){
        g.setDirection(d);
        Point2D p = g.getPosition().plus(d.asVector());
        if(isOutOfBounds(p) || (hasRule("box", "is", "stop") && hasBoxAt(p) )) return ;
        else if (hasHole(p)){
            objects.remove(g);
            return;
        }
        for(GameObject o : objects){
            if(o instanceof Flag && o.getPosition().equals(p)){
               playerIsAlive = false;
            }
        }
        if (g.getPosition().equals(getPlayer().getPosition()) || p.equals(getPlayer().getPosition())){
            playerIsAlive = false;
        }
        else {
            for(GameObject o: getPushables(p)){
                if(!moveObject(o, d)){
                    return;
                }
            }
            g.setPosition(p);
        }
    }

    
      
    public boolean moveObject(GameObject gameObject, Direction d){ //funcao recusiva

        Point2D newPosition = gameObject.getPosition().plus(d.asVector()); //calcula a nova posicao

        if(isBlocked(newPosition)){ //verifica se a nova posicao esta fora dos limites do mapa e se na nova posicao existe algum objeto solido ou com a regra isStop ativa
            return false; //nao faz o movimento
        }

        for(GameObject o : getPushables(newPosition)){ //percorre todos os objetos que podem ser empurrados na nova posicao

            if(gameObject instanceof Trigger){ //ve se foi um trigger que empurrou o objeto

                    if(o instanceof Flag){
                        continue;
                    }
                    
                    if(o instanceof Bomb){ //se for uma bomba
                        ((Bomb)o).acender(); //ativa a bomba
                    }
                    
                    if(o instanceof Acid){ // pode nao servir se metermos mais objetos como trigger
                        playerIsAlive=false;
                        return false;
                    }
                }

            if(gameObject instanceof Acid && o instanceof Rock){
                objects.remove(o);
                objects.add(new PedraADerreter(o.getPosition()));
                continue;
            }
            if(gameObject instanceof Rock && o instanceof Acid){
                objects.remove(gameObject);
                objects.add(new PedraADerreter(o.getPosition()));
                return true;
            }
           
            if(isWord(gameObject) && isWord(o)){
                return false;
            }

            boolean conseguiu = moveObject(o, d); //chamada recursiva: tenta empurrar o objeto da frente na mesma direcao

            if(!conseguiu){ //se o objeto da frente nao se conseguir mover(ex: bateu numa parede)
                return false; //cancela o movimento desse obj e consequentemente dos de tras
            }
            
    }
        gameObject.setPosition(newPosition); // como o objeto pode mover, atualiza a posicao do objeto
        if(hasHole(newPosition)) fallInHole(gameObject);
        return true; //confirma que o objeto se moveu
    }

    public boolean isBlocked(Point2D pos){
        if(isOutOfBounds(pos)) return true; //se sair do mapa e uma posicao bloqueada
        for(GameObject o : objects){
            if((o.getPosition().equals(pos) && !o.isStuck() && (o.isSolid() || hasRule(o.getNameWithoutTraco(), "is", "stop")))){
                return true;
            }
        }
        return false;
    }

    private List<GameObject> getPushables(Point2D pos){ //vai buscar todos os objetos que podem ser empuarrados numa determinada posicao
        List<GameObject> pushables = new ArrayList<>(); //cria a lista que vai guardar os objetos empurraveis
        for(GameObject o : objects){ 
            if(o.getPosition().equals(pos) && !o.isStuck() && (o.isPushable() || hasRule(o.getNameWithoutTraco(), "is", "move"))){
                pushables.add((GameObject) o);
            }
        }
        return pushables;
    }

    public boolean isOutOfBounds(Point2D newPosition){ //verificar se a nova posicao nao sai do mapa
        int xPos = newPosition.getX(); 
        int yPos = newPosition.getY();
        int xSala = this.getX();
        int ySala = this.getY();
        if(xPos < 0 || xPos >= xSala || yPos < 0 || yPos >= ySala){
            return true;
        }
        return false;
    }

    public void checkRule(Point2D pos, Direction d){ //vai ver se o mapa existe a regra se sim adiciona-a a lista de regras

        Word verb = getObjWord(pos); //vai buscar a palavra do meio
        Word before = getObjWord(pos.plus(d.asVector())); //vai buscar a palavra no bloco antes
        Word after = getObjWord(pos.plus((d.opposite().asVector()))); //vai buscar a palavra no bloco depois, utilizando o opposite
            
        if(before != null && after != null && before.tipo() == WordType.SUJEITO && after.tipo() == WordType.PROPRIEDADE){
            rules.add(before.getWord() + verb.getWord() + after.getWord()); //se formar uma frase adiciona regra a lista
        }
    }

    public void updateRules(){ //chama o checkRule para ver se existe alguma regra a adicionar

        rules.clear();   // apaga as regras antigas antes de voltar a ler, uma vez que ao formar uma regra podemos desfazer outra

        for(GameObject o : objects){ //vamos percorrer todos os objetos do mapa para ver onde ha algum verbo
            if (isWord(o) && ((Word) o).tipo() == WordType.VERBO) { 
                checkRule(o.getPosition(), Direction.LEFT); //vai ver se na linha horizontal ha regra
                checkRule(o.getPosition(), Direction.UP); //vai ver se na linha vertical ha regra
            }
        }
    }

    public boolean conflito(){
        boolean stop = hasRule("box", "is", "stop");
        boolean move = hasRule("box", "is", "move");
        boolean win  = hasRule("box", "is", "win");
        return (stop && move) || (move && win);
    }

    public boolean isWord(GameObject obj){
        return obj instanceof Word;
    } 

    public Word getObjWord(Point2D pos){
        for(GameObject o : objects){
            if (o.getPosition().equals(pos) && isWord(o)) {
               return (Word) o; 
            }
        }
        return null;
    }

    public boolean hasRule(String name, String connecter, String rule){ //verifica se existe a regra na lista
        return rules.contains(name + connecter + rule);
    }

    public boolean isWin(){
        for(GameObject o : objects){
            if(o.getPosition().equals(getPlayer().getPosition()) && (o instanceof Flag || hasRule(o.getNameWithoutTraco(), "is", "win"))){
                return true;
            }
        }
        return false;
    }

    public void explodeBomb(Point2D pos){
        List<Point2D> posAExplodir = pos.getWideNeighbourhoodPoints();
        List<GameObject> objARemover = new ArrayList<>();
        List<GameObject> objASubstituir = new ArrayList<>();

        posAExplodir.add(pos);

        //adicionar a lista os objetos que vamos remover e substituir as Wall por CrackedWalls
        for(GameObject o : objects){
            if(posAExplodir.contains(o.getPosition()) && !(o instanceof Dirt)){
                if(o instanceof Wall){
                    objASubstituir.add(new CrackedWall(o.getPosition()));
                }
                objARemover.add(o);
            }
        }
        if(posAExplodir.contains(getPlayer().getPosition())){
            this.playerIsAlive = false;
        }
        for(Point2D p: posAExplodir){
            if(!isOutOfBounds(p)) objASubstituir.add(new Destrocos(p));
        }
        this.objects.removeAll(objARemover);
        this.holes.removeAll(objARemover);
        this.objects.addAll(objASubstituir);
        updateRules();
    }

    public boolean isBabaAlive(){
        return this.playerIsAlive;
    }

    public void tick(){
        List<Bomb> areGoingToExplode = new ArrayList<>();
        List<EfeitoTemporario> efeitosAcabados = new ArrayList<>();

        for(GameObject o : objects){
            if(o instanceof Tickable){
                ((Tickable)o).tick();
            }
            if(o instanceof EfeitoTemporario && ((EfeitoTemporario)o).acabou()){
                efeitosAcabados.add((EfeitoTemporario)o);
            }

            if(o instanceof Bomb && ((Bomb)o).isGoingToExplode()){
                areGoingToExplode.add((Bomb)o);
            }
        }
        for(Tickable b : areGoingToExplode){
            explodeBomb(((Bomb)b).getPosition());
        }
        objects.removeAll(efeitosAcabados);
    }

    private boolean hasBoxAt(Point2D pos){
        for(GameObject o : objects){
            if(o.getPosition().equals(pos) && o instanceof Box && !o.isStuck()){
                return true;
            }
        }
        return false;
    } 

    public boolean hasHole(Point2D pos){
        for(Hole h: holes){
            if(h.getPosition().equals(pos)) return true;
        }
        return false;
    }

    public void createHoles(){
        for( GameObject o : objects)
            if(o instanceof Hole) holes.add((Hole) o);
    }

    public void fallInHole(GameObject obj){
        if(obj instanceof Box){
            ((Box) obj).fallInHole();
            holes.remove(getHole(obj.getPosition())); 
        } 
        else if(obj == player){
            playerIsAlive = false;
        }
        else {
            objects.remove(obj);
        }
    }

    public Hole getHole( Point2D pos){
        for(Hole h: holes){
            if(h.getPosition().equals(pos)) {
                return h;
            }
        }
        return null;
    }
}