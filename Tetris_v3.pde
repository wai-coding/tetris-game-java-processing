//boolean - CONDIÇÃO APENAS É VERDADEIRA OU FALSA
//final - VALORES CONSTANTES
//max - DETERMINA O MAIOR VALOR E RETORNA ESSE VALOR

int w = 20; //LARGURA DO JOGO
int h = 20; //ALTURA DO JOGO
int frames = 30; //EM SEGUNDOS
float limiteDoContador = frames / 5; //TEMPO QUE AS PEÇAS DEMORAM A MOVER UMA UNIDADE VERTICAL
float contadorUpdate = 0; //CONTA ATÉ AO LIMITE
JogoClass jogo;

void setup() {
  size(640, 640);
  frameRate(frames);  
  jogo = new JogoClass(w, h);
  criarPecaRandom(jogo);
}

void draw() {
  background(0);
  JogoClass novoJogo = jogo;
  contadorUpdate++;
 
//ATUALIZA QUANDO CHEGA AO LIMITE
  if (contadorUpdate > limiteDoContador) {
    novoJogo = jogoUpdate(jogo);
    
//VERIFICA SE O JOGO CHEGOU AO FIM
    if (gameOver(novoJogo)) {
      setup();
    }    
     contadorUpdate = 0; //REINICIA O CONTADOR
  }  
  desenhaJogo(novoJogo);
}

//MAPEAMENTO DAS TECLAS
void keyPressed() {
    switch (keyCode) {
      case LEFT:  moverPeca(jogo, moverEsquerda);   break;
      case RIGHT: moverPeca(jogo, moverDireita);    break;
      case DOWN:  descerRapido(jogo);               break;
      case UP:    rodar(jogo);                      break;
      case ESC:   exit();                           break;
      case 'R':   setup();                          break;
    }
  }
