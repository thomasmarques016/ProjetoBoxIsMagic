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
import objects.Debris;
import objects.Dirt;
import objects.ClosedDoor;
import objects.TemporaryEffect;
import objects.Flag;
import objects.GameObject;
import objects.Ghost;
import objects.Grass;
import objects.Hole;
import objects.Key;
import objects.MeltingRock;
import objects.DoorOpening;
import objects.OpenedDoor;
import objects.Portal;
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
    private boolean babaHasKey = false; // variavel que diz se baba tem a chave ou nao

    private boolean playerIsAlive = true;  //guarda se o player esta vivo ou nao
    private int x; // numero de colunas
    private int y; // numero de linhas
    List<Portal> portais = new ArrayList<>();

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

    //metodo que le um ficheiro para depois criar a sala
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
        r.getPortais();
        r.updateRules(); // carrega as regras, podem ja estar regras formadas sem nenhum movimento
        return r; // retorna a sala
    }


    // metodo que cria o objeto
    private static GameObject createObject(String name, Point2D pos, String[] comp){
        switch (name) { //usamos um switch para alternar a criacao de um objeto consoante o seu nome

            case "baba": // se for o baba, vemos a quarta posicao da comp e verificamos se corresponde as letras das direcoes
                String c = comp[3];
                if(!c.equals("l") && !c.equals("r") && !c.equals("u") && !c.equals("d")){
                    throw new IllegalArgumentException("A direcao do baba e invalida");
                }     
                return new Baba(pos, comp[3]); // se nao for lancada a excecao criamos o baba


            case "ghost":  // se for o ghost, vemos a quarta posicao da comp e verificamos se corresponde as letras das direcoes
                String x = comp[3];
                if(!x.equals("l") && !x.equals("r") && !x.equals("u") && !x.equals("d")){
                    throw new IllegalArgumentException("A direcao do ghost e invalida");
                }    
                return new Ghost(pos, comp[3]); // se nao for lancada a excecao criamos o ghost

            // para cada dos objetos restante, criamo-los com a posicao passada pelo parametro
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
            case "door" : return new ClosedDoor(pos);
            case "key" : return new Key(pos);
            case "portal" : return new Portal(pos);
        
            // lanca excecao se nao existir objeto com tal nome
            default:
                throw new IllegalArgumentException("Objeto desconhecido: " + name);
        }
    }

    // retorna o player da sala do tipo Baba
    public Baba getPlayer() {
        return player;
    }


    /*Criamos um metodo boleano para sabermos se movemos o baba e posteriormente no motor incrementar os moves
    Este metodo chama a funcao recursiva moveObject para mover o baba e todos os objetos pushable
    Se foi possivel mover o baba, movemos tambem os fantasmas na direcao oposta, atraves da funcao moveGhost()
    No fim, atualiza as regras e retorna se o baba se moveu ou nao
    */
    public boolean move(Direction d) {
        boolean andou = false; // variavel que guarda se o baba se moveu ou nao
        Baba baba = getPlayer(); //vai buscar o player
        baba.setDirection(d); //vira o baba para a direcao para onde o mesmo vai andar
        Direction opp = d.opposite(); // para usarmos como direcao do fantasma

        //comeca o movimento recursivo do Baba(vai empurar objetos pushable) para direcao 
        if(moveObject(baba, d)){ // se conseguirmos mover o baba
            andou = true; // o baba moveu-se e colocamos a variavel a true
            for(Ghost g: getGhosts()){ // percoremos a lista de fantasmas
                moveGhost(g, opp); //movemos cada fantasma para a direcao oposta a do baba
            }
        }
        updateRules(); //apos cada movimento do baba, verifica todas as regras da sala
        return andou; // retorna se o baba se moveu ou nao
    }

    // retorna a lista de fantasmas do mapa atual
    private List<Ghost> getGhosts(){
        List<Ghost> ghosts = new ArrayList<>();
        for(GameObject o: objects){
            if(o instanceof Ghost){
                ghosts.add((Ghost) o);
            }
        }
        return ghosts;
    }

    /* 
    Funcao que move um Ghost
    tentamos mover o fantasma na direcao indicada, 
    se for para fora do mapa ou houver uma regra que impeca fazemos return;
    se houver um buraco removemos o fantasma e fazemos return;
    se o fantasma se mover para uma Flag, baba morre;
    se tocar no baba, baba morre;
    se tiver um objeto e nao der para empurar para a frente, faz return;

    se chegar ao fim, movemos o fantasma para a nova posicao

    */
    private void moveGhost(Ghost g ,Direction d){
        g.setDirection(d); // viramos o fantasma para a direcao d (vai receber a direcao oposta a do baba)
        Point2D p = g.getPosition().plus(d.asVector()); // calcula a nova posicao do fantasma

        /*se a nova posicao estiver fora dos limites do mapa ou 
        se houver uma box na nova posicao e em simultaneo uma regra box is stop ativa
        fazemos return logo nao se move
        */
        if(isOutOfBounds(p) || (hasRule("box", "is", "stop") && hasBoxAt(p) )) return ;

        // se houver um buraco na nova posicao removemos o fantasma
        else if (hasHole(p)){
            objects.remove(g);
            return;
        }

        // percorrenos a lista de objetos do mapa
        for(GameObject o : objects){
            // se a nova posicao para onde o fantasma vai tiver uma Flag o baba morre
            if(o instanceof Flag && o.getPosition().equals(p)){
               playerIsAlive = false;
            }
        }
        /* se a posicao do fantasma (antes de se mover) for igual a posicao do baba ou
        se a nova posicao do fantasma for igual a posicao do baba
        baba morre
        */
        if (g.getPosition().equals(getPlayer().getPosition()) || p.equals(getPlayer().getPosition())){
            playerIsAlive = false;
        }
        // se nao, percorremos a lista de objetos pushables na posicao nova do fantasta
        else {
            for(GameObject o: getPushables(p)){

                // tentamos mover o pushable na direcao d, se nao conseguirmos damos return e nao se move
                if(!moveObject(o, d)){
                    return;
                }
            }
            // movemos o fantasta para a nova posicao
            g.setPosition(p);
        }
    }

    // retorna caso exista alguma porta numa determinada posicao
    private ClosedDoor getDoor(Point2D pos){
        for(GameObject g: objects){
            if(g.getPosition().equals(pos) && g instanceof ClosedDoor) return ((ClosedDoor) g);
        }
        return null;
    }

    
    /*
    Funcao recursiva que tenta mover um objeto uma casa na direcao d.
        - Se a casa da frente estiver bloqueada (fora do mapa, objeto solido ou com a regra STOP), nao se mexe.
        - Para cada objeto empurravel na casa da frente:
        - se quem empurra e Trigger (a Baba): passa por cima da bandeira, acende a bomba e morre se empurrar o acido diretamente;
        - o acido derrete a pedra, quer a empurre quer seja empurrado por ela;
        - duas palavras seguidas nao se podem empurrar;
        - nos outros casos, chama-se a si propria para empurrar o objeto da frente;
    se esse nao se conseguir mover, este tambem nao se move.
        - Se o movimento for possivel, muda a posicao do objeto e verifica se caiu num buraco.
    Devolve true se o objeto se moveu e false se nao se moveu.
*/
    private boolean moveObject(GameObject gameObject, Direction d){ //funcao recursiva

        Point2D newPosition = gameObject.getPosition().plus(d.asVector()); //calcula a nova posicao

        // vamos verificar antes do isBlocked porque a Door e solida por isso se metessemos depois nunca iria chegar ate la
        if(gameObject instanceof Trigger){ // se for a Baba a mexer-se
            ClosedDoor porta = getDoor(newPosition); // obtemos a porta na posicao nova
            if(porta != null){ // se na posicao nova houver uma casa
                if(babaHasKey){ // se o baba tiver a chave
                    objects.remove(porta); // removemos a porta
                    objects.add(new OpenedDoor(newPosition));  // vamos adicionar uma porta aberta
                    objects.add(new DoorOpening(newPosition));  // vamos adicionamos por cima um objeto do tipo efeito temporario (porta a abrir)
                    babaHasKey = false; // a chave foi usada, o icone desaparece
                }
                return false; // se o baba nao tiver chave ou se a porta ainda estiver a abrir nao avanca
            }
        }

        if(isBlocked(newPosition)){ //verifica se a nova posicao esta fora dos limites do mapa e se na nova posicao existe algum objeto solido ou com a regra isStop ativa
            return false; //nao faz o movimento
        }

        for(GameObject o : getPushables(newPosition)){ //percorre todos os objetos que podem ser empurrados na nova posicao

            if(gameObject instanceof Trigger){ //ve se foi um trigger que empurrou o objeto

                    if(o instanceof Key){ // se o objeto a ser empurrado for uma chave
                        objects.remove(o); // removemos a chave 
                        this.babaHasKey=true; // dizemos a room que o baba tem a chave
                        continue; // cotinua pois temos de fazer setPosition do baba
                        
                    }
                    
                    if(o instanceof Flag){ // se o objeto que vai ser empurrado for uma Flag, salta para o proximo objeto para o baba conseguir chegar ao Flag
                        continue;
                    }
                    
                    if(o instanceof Bomb){ //se o objeto que vai ser empurrado for uma bomba
                        ((Bomb)o).acender(); //acende sempre que a Baba a empurra, mesmo que a bomba nao se consiga mexer
                    }
                    
                    // pode nao servir se metermos mais objetos como trigger
                    if(o instanceof Acid){ // se o objeto que vai ser empurrado for um Acid
                        playerIsAlive=false; // baba morre
                        return false; // nao faz move
                    }
                }

            // se o objeto que empurra e Acid e o que vai ser empurrado for Rock
            if(gameObject instanceof Acid && o instanceof Rock){
                objects.remove(o); // removemos o Rock
                objects.add(new MeltingRock(o.getPosition())); // adicionamos na lista de objetos um objeto do tipo efeito temporario na posicao onde estava a Rock
                continue; // e salta para o proximo objeto
            }

            // se o objeto que empurra e Rock e o que vai ser empurrado for Acid
            if(gameObject instanceof Rock && o instanceof Acid){
                objects.remove(gameObject); // removemos o Rock
                objects.add(new MeltingRock(o.getPosition())); // adicionamos na lista de objetos um objeto do tipo efeito temporario na posicao onde esta o Acid
                return true; //a pedra derreteu a casa dela fica livre e quem a empurrava pode avancar
            }
           

            // se o objeto que empurra e Word e o que vai ser empurrado for Word
            if(isWord(gameObject) && isWord(o)){
                return false; // retorna falso
            }

            boolean conseguiu = moveObject(o, d); //chamada recursiva: tenta empurrar o objeto da frente na mesma direcao

            if(!conseguiu){ //se o objeto da frente nao se conseguir mover(ex: bateu numa parede)
                return false; //cancela o movimento desse obj e consequentemente dos de tras
            }
            
    }
        gameObject.setPosition(newPosition); // como o objeto pode mover, atualiza a posicao do objeto
        if(hasHole(newPosition)) fallInHole(gameObject); // se houver um buraco na nova posicao chamamos fallInHole(): a caixa tapa-o, a Baba morre, os outros desaparecem
        Portal portal = getPortal(newPosition);

        if(portal != null && portais.size() > 1){
            double random = (Math.random() * 100) / portais.size();
            Portal novo = portais.get(1);
            player.setPosition(novo.getPosition());
        }
        return true; //confirma que o objeto se moveu
    }

    // retorna se a posicao esta bloqueada ou nao
    private boolean isBlocked(Point2D pos){
        if(isOutOfBounds(pos)) return true; //se sair do mapa e uma posicao bloqueada
        for(GameObject o : objects){ // percorremos a lista de objects
            /* se a posicao for igual ao pos e:
            se o objeto nao estiver preso e for solido ou se nao estiver preso e houver a regra objeto e stop entao a posicao esta bloqueada 
            */
            if((o.getPosition().equals(pos) && !o.isStuck() && (o.isSolid() || hasRule(o.getNameWithoutTraco(), "is", "stop")))){
                return true;
            }
        }
        // se nao retorna false
        return false;
    }

    // retorna se o Baba tem a chave ou nao
    public boolean babaTemChave(){
        return babaHasKey;
    }

    // retorna a lista de objetos empurraveis numa determinada posicao
    private List<GameObject> getPushables(Point2D pos){ 
        List<GameObject> pushables = new ArrayList<>(); //cria a lista que vai guardar os objetos empurraveis
        for(GameObject o : objects){ // vamos percorrer a lista de objetos 

            /* se a posicao for igual ao pos e:
            se o objeto nao estiver preso e for pushable ou se nao estiver preso e houver a regra objeto e move entao a adicionamos a lista pushables
            */
            if(o.getPosition().equals(pos) && !o.isStuck() && (o.isPushable() || hasRule(o.getNameWithoutTraco(), "is", "move"))){
                pushables.add((GameObject) o);
            }
        }
        return pushables;
    }

    // retorna se uma posicao esta dentro dos limites do mapa ou nao
    private boolean isOutOfBounds(Point2D newPosition){ 
        int xPos = newPosition.getX(); // posicao x
        int yPos = newPosition.getY(); // posicao y
        if(xPos < 0 || xPos >= this.x || yPos < 0 || yPos >= this.y){
            return true;
        }
        return false;
    }

    //vai ver se o mapa existe a regra se sim adiciona-a a lista de regras
    private void checkRule(Point2D pos, Direction d){ 

        Word verb = getObjWord(pos); //vai buscar a palavra do meio
        Word before = getObjWord(pos.plus(d.asVector())); //vai buscar a palavra no bloco antes
        Word after = getObjWord(pos.plus((d.opposite().asVector()))); //vai buscar a palavra no bloco depois, utilizando o opposite
            
        if(before != null && after != null && before.tipo() == WordType.SUJEITO && after.tipo() == WordType.PROPRIEDADE){
            rules.add(before.getWord() + verb.getWord() + after.getWord()); //se formar uma frase adiciona regra a lista
        }
    }

    //chama o checkRule para ver se existe alguma regra a adicionar
    private void updateRules(){ 

        rules.clear();   // apaga as regras antigas antes de voltar a ler

        for(GameObject o : objects){ //vamos percorrer todos os objetos do mapa para ver onde ha algum verbo
            if (isWord(o) && ((Word) o).tipo() == WordType.VERBO) { 
                checkRule(o.getPosition(), Direction.LEFT); //vai ver se na linha horizontal ha regra
                checkRule(o.getPosition(), Direction.UP); //vai ver se na linha vertical ha regra
            }
        }
    }

    // vamos verificar se existe conflito de regras
    public boolean conflito(){
        boolean stop = hasRule("box", "is", "stop");
        boolean move = hasRule("box", "is", "move");
        boolean win  = hasRule("box", "is", "win");
        return (stop && move) || (move && win);
    }

    // retorna se o objeto for uma Word
    private boolean isWord(GameObject obj){
        return obj instanceof Word;
    } 

    // retorna caso exista um objeto word na posicao passada no parametro
    private Word getObjWord(Point2D pos){
        for(GameObject o : objects){
            if (o.getPosition().equals(pos) && isWord(o)) {
               return (Word) o; 
            }
        }
        return null;
    }

    //verifica se existe a regra na lista
    private boolean hasRule(String name, String connecter, String rule){ 
        return rules.contains(name + connecter + rule);
    }

    // retorna true se o player ganhou
    public boolean isWin(){
        for(GameObject o : objects){
            // a posicao do player for igual a posicao da bandeira ou se for igual a posicao de um objeto que tenha a regra is win, retorna true
            if(o.getPosition().equals(getPlayer().getPosition()) && (o instanceof Flag || hasRule(o.getNameWithoutTraco(), "is", "win"))){
                return true;
            }
        }
        return false;
    }

        // faz tick nos objetos tickables
    public void tick(){
        List<Bomb> areGoingToExplode = new ArrayList<>(); // lista de bombas prontas para explodir
        List<TemporaryEffect> efeitosAcabados = new ArrayList<>();  // lista de efeitos acabados

        //percorremos a lista de objetos do mapa 
        for(GameObject o : objects){ 

            // fazemos tick() em todos os objetos tickables
            if(o instanceof Tickable){ 
                ((Tickable)o).tickTickable();
            }
            // se o objeto for um efeito temporario e se acabou, adicionamos a lista de efeitos acabados
            if(o instanceof TemporaryEffect && ((TemporaryEffect)o).acabou()){ 
                efeitosAcabados.add((TemporaryEffect)o);
            }
            // se o objeto for uma bomba e esta pronta para explodir, adicionamos a lista areGoingToExplode
            if(o instanceof Bomb && ((Bomb)o).isGoingToExplode()){
                areGoingToExplode.add((Bomb)o);
            }
        }
        // percorremos a lista areGoingToExplode e mandamos explodir cada Bomb
        for(Tickable b : areGoingToExplode){
            explodeBomb(((Bomb)b).getPosition());
        }
        // removemos todos os efeitos acabados
        objects.removeAll(efeitosAcabados);
    }


    // explode a bomba que esta numa determinada posicao
    private void explodeBomb(Point2D pos){
        List<Point2D> posAExplodir = pos.getWideNeighbourhoodPoints(); //lista de posicoes que vao explodir, getWideNeighbourhoodPoints() da as posicoes adjacentes
        List<GameObject> objARemover = new ArrayList<>(); // lista para guardar os objetos a remover
        List<GameObject> objASubstituir = new ArrayList<>(); // lista para guardar os objetos a substituir

        posAExplodir.add(pos); // adicionamos a propria posicao da bomba

        //adicionar a lista os objetos que vamos remover e substituir as Wall por CrackedWalls
        for(GameObject o : objects){ // percorremos a lista de objetos

            // se a lista de posicoes a explodir tiver a posicao do objeto o e nao for Dirt(nao e removido)
            if(posAExplodir.contains(o.getPosition()) && !(o instanceof Dirt)){ 
                // se for Wall , adicionamos na lista de objetos a substituir um objeto novo - CrackedWall na posicao da parede
                if(o instanceof Wall){
                    objASubstituir.add(new CrackedWall(o.getPosition()));
                }
                // adicionamos todos os objetos que estao nas posicoes a explodir (excepto o Dirt)
                objARemover.add(o);
            }
        }
        // se a lista de posicoes a explodir tiver a posicao do player, o player morre
        if(posAExplodir.contains(getPlayer().getPosition())){
            this.playerIsAlive = false;
        }

        // para todas as posicoes a explodir que estejam dentro do mapa, adicionamos um novo objeto do tipo efeito temporario (destrocos) na lista de objetos a substituir
        for(Point2D p: posAExplodir){
            if(!isOutOfBounds(p)) objASubstituir.add(new Debris(p));
        }
        //removemos todos os objetos que estao na lista de objetos a remover da lista de objetos do mapa
        this.objects.removeAll(objARemover);
        this.holes.removeAll(objARemover); //removemos todos os objetos que estao na lista de objetos a remover da lista de holes do mapa
        this.objects.addAll(objASubstituir); // adicionamos a lista de objetos do mapa os objetos da lista objASubstituir
        // atualiza as regras, pode ter desaparecido alguma Word
        updateRules();
    }

    // retorna se o baba esta vivo
    public boolean isBabaAlive(){
        return this.playerIsAlive;
    }

    //usamos no moveGhost
    // retorna se existe alguma Box nao presa numa determinada posicao
    private boolean hasBoxAt(Point2D pos){
        for(GameObject o : objects){
            if(o.getPosition().equals(pos) && o instanceof Box && !o.isStuck()){
                return true;
            }
        }
        return false;
    } 

    //retorna se existe um Hole numa determinada posicao 
    private boolean hasHole(Point2D pos){
        for(Hole h: holes){
            if(h.getPosition().equals(pos)) return true;
        }
        return false;
    }

    // cria a lista de Holes
    private void createHoles(){
        for( GameObject o : objects)
            if(o instanceof Hole) holes.add((Hole) o);
    }

    // trata o objeto que caiu no Hole
    private void fallInHole(GameObject obj){
        // se o objeto for uma box chamamos fallInHoleBox()
        if(obj instanceof Box){
            ((Box) obj).fallInHoleBox();
            holes.remove(getHole(obj.getPosition())); // removemos a Hole da lista de holes (o buraco deixa de apanhar objetos) mas continua desenhado numa das camadas a baixo
        } 
        // se o objeto for o player , o player morre
        else if(obj == player){
            playerIsAlive = false;
        }
        // se for outro objeto que nao o baba ou a caixa, removemos o objeto do mapa, removendo da lista de objetos
        else {
            objects.remove(obj);
        }
    }

    // retorna caso exista um buraco numa determinada posicao
    private Hole getHole( Point2D pos){
        for(Hole h: holes){
            if(h.getPosition().equals(pos)) {
                return h;
            }
        }
        return null;
    }

    private void getPortais(){
        for(GameObject o : objects){
            if(o instanceof Portal){
               portais.add((Portal) o);
            }
        }
    }

   private Portal getPortal(Point2D pos){
        for(GameObject o : objects){
            if(o instanceof Portal){
            return (Portal) o;
            }
        }
        return null;
   }
}