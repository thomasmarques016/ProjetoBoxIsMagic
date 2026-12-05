BOX IS MAGIC
============
 
POO, ISCTE-IUL, 2026/2027
Inês Xu (139654) e Thomas Marques (138800)
 
 
COMO JOGAR:
 
Executar a classe pt.iscte.poo.game.Main a partir da raiz do projeto (o jogo lê as pastas rooms e images e o ficheiro highscores.txt).
 
  Setas : mover o Baba
  R     : recomeçar o nível
 
O objetivo é levar o Baba até à bandeira, ou até um objeto com a regra WIN.


 
O QUE FOI IMPLEMENTADO:
 
- Todos os objetos do enunciado: Baba, Wall, Cracked Wall, Hole, Grass, Rock, Box, Flag, Bomb, Acid, Ghost e as Words: BOX, IS, WIN, MOVE e STOP;
- Regras formadas pelas palavras na horizontal e na vertical (BOX / IS / STOP / MOVE / WIN) e se houver regras em conflito, o nível recomeça;
- Vários níveis, lidos da pasta "rooms" por ordem do nome;
- Highscores: score = tempo * movimentos (menor é melhor), top 10 guardado em highscores.txt no formato nome,tempo,moves;
- Um nível inválido mostra uma mensagem de erro e fecha o jogo.
 
 
DECISÕES TOMADAS:
 
- A bomba acende sempre que o Baba a empurra, mesmo que não se consiga mexer, e explode 10 ticks (cerca de 5 s) depois;
- O Baba passa por cima da bandeira em vez de a empurrar enquanto que os outros objetos podem empurrá-la;
- O ácido derrete a pedra nos dois sentidos e não desaparece;
- O tempo e os movimentos contam o jogo inteiro: não recomeçam com R nem ao passar de nível;
- A explosão destrói tudo à volta exceto o chão (incluindo buracos, palavras e fantasmas);
- Uma caixa que cai num buraco fica presa e passa a funcionar como chão;
- Os métodos auxiliares que criámos são privados (encapsulamento), porém os métodos processTick(), updateGUI() e addObject() mantiveram-se públicos tal como vinham no código-base, apesar de só serem usados dentro da própria classe.
 
 
EXTRAS:
 
- Imagens novas para a bomba acesa, a bomba quase a explodir, a explosão, os destroços e a pedra a derreter;
- Efeitos temporários (destroços da explosão e pedra a derreter no ácido) que desaparecem ao fim de 2 ticks, com uma classe abstrata TemporaryEffect como superclasse comum;
- Os níveis são lidos da pasta rooms, por isso podem ser acrescentados sem alterar o código.
- Chave e porta: o Baba apanha a chave (aparece um ícone no canto) e com ela abre a porta, com animação;
 
 
LIMITAÇÕES CONHECIDAS:
 
- A morte do Baba só é detetada no tick seguinte;
- Se o fantasma empurrar um objeto para a casa do Baba, ficam sobrepostos;
- Sem regras ativas sobre a caixa, outros objetos podem ser empurrados para cima dela;
- Dois objetos sobrepostos são empurrados um de cada vez, ficando um atrás do outro.

USO DE IA:
 
Descrito no ficheiro UsoIA.
 