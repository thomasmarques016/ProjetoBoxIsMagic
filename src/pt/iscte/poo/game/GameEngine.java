package pt.iscte.poo.game;

import java.awt.event.KeyEvent; //codigos das teclas
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import objects.Baba;
import objects.KeyIcon;
import pt.iscte.poo.gui.ImageGUI;  //janela do jogo
import pt.iscte.poo.observer.Observed; //observado(observavel)
import pt.iscte.poo.observer.Observer; //observador
import pt.iscte.poo.utils.Direction; //direcoes(up, down, left, right)

public class GameEngine implements Observer { //motor do jogo, e observador da janela(ImageGUI)

    private static GameEngine INSTANCE = new GameEngine(); //cria motor do jogo
    private List<File> roomFiles = new ArrayList<>();
    private static final String ROOMS_DIRECTORY = "rooms";
    private static final String HIGHSCORES_FILE = "highscores.txt"; 
    private int level;

    private Room currentRoom;
    private int lastTickProcessed = 0; //quantos ticks ja foram tratados pelo motor
    private int moves = 0;
    private long tempoInicial;
    private ArrayList<String> melhoresScores= new ArrayList<>();


    // Cria o motor do jogo
    private GameEngine() {
        this.level = 0; // define o primeiro nivel
        getAllRooms(new File(ROOMS_DIRECTORY)); // carrega a lista de rooms
        tempoInicial = System.currentTimeMillis(); // inicializa o temporizador
        startLevel(); // inicializa a sala com o nivel 0
        updateGUI(); //desenhar mapa
        readFileScores(); // le o ficheiro dos highscores e carrega lista melhoresScores
    }


    // lista todos os ficheiros da diretoria que contem as salas, colocando-as na arrayList roomFiles, que vai ser utilizada para carregar os niveis por ordem
    private void getAllRooms(File dir){
        File[] rooms = dir.listFiles(); // listamos os ficheiros da diretoria que recebemos como parametro num array de ficheiros chamado rooms
        if(rooms != null){ // se o array de rooms for diferente de null vamos percorre-lo
            for(int i = 0; i< rooms.length; i++){
                if(rooms[i].isFile() && rooms[i].getName().endsWith(".txt")){ // se o conteudo a posicao atual for um ficheiro e tiver a extensao .txt
                    roomFiles.add(rooms[i]); // adicionamos a lista de salas
                }
            }
        }
        if(roomFiles.isEmpty()){ // se a lista roomFiles estiver vazia damos erro na consola e lancamos uma excecao
            System.err.println("Erro no metodo getAllRooms, lista vazia"); 
            throw new IllegalArgumentException("Erro ao carregar as salas");
        }

        roomFiles.sort((a,b) -> a.getName().compareTo(b.getName())); // depois de adicionarmos os ficheiros de todas as salas a lista, ordenamos usando sort com expressao lambda como comparator
        
    } 



	public static GameEngine getInstance() {  //retorna o motor de jogo atual
		return INSTANCE;
	}

    /*
    A cada tick e a cada tecla que seja pressionada pelo jogador e chamado o metodo notifyObservers() 
    que chama este metodo e

    verifica se foi pressionada alguma tecla, se sim verifica qual foi e
    executa o comportamento definido para essa tecla, se existir.
    Verifica se existe algum conflito entre as regras da sala e reincia o nivel.
    Verifica se o jogador venceu:
        -Se for o ultimo nivel, pede o nome ao utilizador e e chama a funcao addMelhoresScores;
        -Se nao for o ultimo nivel, processa a passagem de nivel.
    Verifica se existe algum tick que ainda nao foi processado e se sim processa-o
    Atualiza a janela, redesenhando-a, chamando a funcao updade do ImageGUI.
    */
    @Override
    public void update(Observed source) { //E chamado sempre que acontece algo, como uma tecla ou um tick, recebe a janela atual

        if (ImageGUI.getInstance().wasKeyPressed()) {    //carregaram numa tecla na janela atual?
            int k = ImageGUI.getInstance().keyPressed();   //que tecla carregaram na janela atual??

        if (k == KeyEvent.VK_R) {          // tecla R recomeca o nivel
            startLevel(); // reinicia o nivel
            updateGUI(); // atualiza as imagens
            ImageGUI.getInstance().showMessage("Nivel reiniciado", "Nivel: " + level); 
        }

            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) { //A tecla pressionada foi uma seta?
                Direction d = Direction.directionFor(k); //Se sim, guardamos a direcao
                if(currentRoom.move(d)){ // se conseguirmos mover o player
                    moves++ ; //incrementamos os movimentos
                }
                
                if(currentRoom.conflito()){ // se houver algum conflito (duas regras nao compativeis)
                    startLevel(); // reiniciamos o nivel
                    ImageGUI.getInstance().showMessage("Conflito de regras", "Tenta Novamente \n Nivel: " + this.level);
                }

                else if(currentRoom.isWin()){ // se ganhou 

                    // se for o ultimo nivel
                    if (this.level == roomFiles.size() - 1){ 
                        int tempoFinal = getTotalSeconds();  // obtemos o tempo total de jogo
                        String nome = ImageGUI.getInstance().showInputDialog("Dados do Jogador", "Nome: "); // pedimos o nome ao utilizador, para colocar nos scores
                        if (nome == null || nome.isBlank()) { // se o nome for nulo (cancelar), se for espacos ou vazio 
                            nome = "Anonimo";  // metemos como anonimo
                        }
                        nome = nome.replace(",", ""); // se houver virgulas no nome, retiramos
                        addmelhoresScores(nome, tempoFinal, moves); // adicionamos na 
                        writeFile();
                        ImageGUI.getInstance().showMessage("Fim do jogo", "Parabens! Terminaste todos os niveis \n moves:" + moves +"\n Time:" + timeToString(tempoFinal));
                        ImageGUI.getInstance().showMessage("Melhores tempos", readScores());
                        System.exit(0);
                    }

                    // se nao for o ultimo nivel
                    else{
                        levelUp(); // passamos para o proximo 
                    }
                }
                updateGUI(); //atualizar a posicao nova do baba, nao aparece na janela, ou seja e guardado em memoria
            }
        }
        int t = ImageGUI.getInstance().getTicks(); //pergunta a janela quantos ticks ja passaram desde o inicio do jogo
        while (lastTickProcessed < t) { //se ainda nao atualizou 
            processTick(); //processar o tick
        }
        ImageGUI.getInstance().update(); //Diz a janela para redesenhar, este sim redesenha na parte grafica
    }

    //Escreve a mensagem que fica no cabecalho da janela
    private void updateStatus() {
    ImageGUI.getInstance().setStatusMessage("Nivel " + level + " | moves: " + moves + " | Time: " + timeToString(getTotalSeconds()) + "| R: reiniciar");
    }

    /*
    Processa os ticks incrementando o ultimo tick processado e chamando a funcao tick da room, para processar objetos Tickable.
    Verifica se o jogo pode continuar, se nao reinicia
    */
    public void processTick() {
        lastTickProcessed++; //incrementa o ultimo tick processado
        currentRoom.tick();
        //Se o baba morrer ou se existir algum conflito de regras
        if(!currentRoom.isBabaAlive() || currentRoom.conflito()){  
            startLevel(); //reiciamos o nivel
            ImageGUI.getInstance().showMessage("Morreste", "Tenta Novamente \n Nivel: " + this.level);
        }
        updateStatus(); //rescreve a mensagem do cabecalho
        updateGUI(); //redesenha a janela
    }

    //redesenha a janela
    public void updateGUI() {
        if (currentRoom != null) { //se o mapa nao for null
            ImageGUI.getInstance().clearImages(); //limpa todas as imagens do mapa
            ImageGUI.getInstance().addImages(currentRoom.getObjects()); //redesenha todas as imagens atualizadas

            if(currentRoom.babaTemChave()){ // mostra o icone na posicao (0,0) enquanto a Baba tiver a chave
                ImageGUI.getInstance().addImage(new KeyIcon());
}
        }
    }


    //retorna o objeto player da room atual
    public Baba getPlayer() {
        return currentRoom.getPlayer(); 
    }

    //Processa o nivel seguinte
    private void levelUp(){
        ImageGUI.getInstance().showMessage("Nivel concluido", "Passaste o nivel " + level + "!" + "\nmoves: " + moves + "\nTime: " + timeToString(getTotalSeconds())); //mostra uma mensagem ao user 
        level++; //incrementa o level
        startLevel(); //comeca o novo nivel
    }


    // comeca a sala no nivel atual
    private void startLevel(){
        try{ // fazemos um try-catch para ler o ficheiro do nivel em que estamos
            this.currentRoom = Room.readRoom(roomFiles.get(level)); // a sala atual vai ser o que for lido pelo readRoom quando lhe atribuimos como parametro o ficheiro da lista de salas no indice do nivel atual
        }
        catch(IllegalArgumentException e){ // se a readRoom lancar alguma excecao apanhamos e tratamos
            ImageGUI.getInstance().showMessage("ERRO", e.getMessage());
            System.exit(1); // sai
        }
    }

    // retorna o tempo total de jogo
    private int getTotalSeconds() { 
    return (int) ((System.currentTimeMillis() - tempoInicial) / 1000);
    }

    // retorna o tempo no formato min:sec
    private String timeToString(int totalSeconds) {
    int min = totalSeconds / 60;
    int seg = totalSeconds % 60;
    if (seg < 10) {
        return min + ":0" + seg;
    }
    return min + ":" + seg;
}

    /*
    Adiciona, por ordem(sendo o menor score primeiro), a linha do score, que pretendemos introduzir.
    Se a lista tiver mais do que 10 linhas guardadas vamos retirar a ultima 
     */
    private void addmelhoresScores(String nome, int tempo, int moves){
        boolean adicionou = false; //variavel para verificar se os dados do jogo foram registados
        int score = tempo * moves; //variavel que guarda o score

        for(int i = 0; i < melhoresScores.size(); i++){ //vamos percorrer a lista de melhores scores
            String [] partes = melhoresScores.get(i).split(","); //dividimos a linha pelas virgulas 
            int t = Integer.parseInt(partes[1]); //passamos o tempo para um integer
            int mov = Integer.parseInt(partes[2]); //passamos o tempo para um integer
            int scoreF = t * mov; //calculamos o score da linha atual
            
        if (score <= scoreF){ //se o score que linha que vamos adicionar for menor do que o score da linha atual
            //adcionamos a linha do score, que se pretende introduzir, na posicao do score da linha atual 
            melhoresScores.add(i, nome + "," + tempo + "," + moves); 
            adicionou = true; //registou
            break; //se ja adicionou nao podemos continuar, damos break;
        }
        }
        //se nao adicionou(nao era menor) adicionamos a linha do score a ultima posicao da lista
        if(!adicionou){
            melhoresScores.add(nome + "," + tempo + "," + moves);
        }
        //Enquanto a lista for maior do que 10 retiramos a ultima linha(nao entra nos 10 melhores)
        while (melhoresScores.size()>10) {
            melhoresScores.remove(melhoresScores.size()-1);
        }  
    }

    //Escreve ou reescreve no ficheiro a lista atualizada melhoresScores
    private void writeFile(){
        try{ //fazemos um try-catch para caso o ficheiro definido em HIGHSCORES_FILE nao possa ser criado ou nao possa ser escrito
            PrintWriter pw = new PrintWriter(new File(HIGHSCORES_FILE)); //cria ou apaga tudo o que estava escrito
            //percorre a lista melhoresScores
            for (String m : melhoresScores){ 
                pw.println(m); //escreve ou rescreve a linha no ficheiro
            }
            pw.close(); //fecha o ficheiro 
        }
        catch (FileNotFoundException e) { //caso o ficheiro definido em HIGHSCORES_FILE nao possa ser criado ou nao possa ser escrito
        System.err.println("Nao foi possivel guardar os highscores");
    }
    }

    // le o ficheiro definido em HIGHSCORES_FILE usando o scanner e carrega a lista melhoresScores 
    private void readFileScores (){
        File file = new File(HIGHSCORES_FILE); // da um caminho para um ficheiro com o nome definido para o atributo HIGHSCORES_FILE
        String line = ""; // iniciamos a string como vazia
        try{ 
            Scanner sc = new Scanner(file); // criamos um scanner para ler o ficheiro
            while (sc.hasNextLine()) { // enquanto tiver proxima linha
                line = sc.nextLine(); // line e igual ao conteudo da proxima linha
                if(line.isBlank()){ // se a linha for espacos ou vazias continua sem fazer nada
                    continue;
                }
                try{ // fazemos este try-catch para apanhar possiveis excecoes geradas pela passagem de string para integer e se nao for nao forem dados os parametros necessarios
                    String [] partes = line.split(","); // dividimos a linha pelas virgulas e metemos cada componente numa posicao do array
                    Integer.parseInt(partes[1]); // o tempo tem de ser um numero
                    Integer.parseInt(partes[2]); // move tem de ser um numero
                    melhoresScores.add(line); // adicionamos na arraylist melhoresScores a linha que le do ficheiro
                }
                catch (NumberFormatException | IndexOutOfBoundsException e){ // apanhar se tempo e move nao forem numeros e se nao forem exatamente 3 partes
                    System.err.println("Linha de HighScores invalida foi ignorada" + line); // se ficheiro tiver alguma linha invalida, damos erro no terminal mas continuamos
                }
            }
            sc.close(); // fechamos o scanner para libertar o ficheiro
        }
        catch (FileNotFoundException e){ // apanhamos a excecao caso o ficheiro nao exista ou nao possa ser acedido
            System.err.println("Nao foi possivel ler os highscores");// primeira vez que se joga: ainda nao ha pontuacoes
        } 
    }

    //Vai ler a lista as melhores pontuacoes para apresentar ao jogador no fim do jogo
    private String readScores(){
        String retorno = "POSICAO | NOME | TEMPO | MOVES \n";
        for(int i = 0; i < melhoresScores.size(); i++){
            int pos = i + 1;
            String[] partes = melhoresScores.get(i).split(",");
            retorno += pos + " | " + partes[0] + " | " + partes[1] + " | " + partes[2] + "\n";
        }
        return retorno;
    }

}
