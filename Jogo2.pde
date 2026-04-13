final int moverEsquerda = -1;
final int moverDireita = 1;

boolean pecaEstaPresa(JogoClass jogo)
{
  PecaClass peca = jogo.pecaACair;  
  if (peca == null)
    return false;
    
  boolean[][] pecas = jogo.peca;
  BlocosClass[] blocos = peca.blocos;
  
  boolean preso = false;
  for (int i = 0; (i < blocosCont) && (!preso); i++) {
    if (blocos[i].blocosXPos >= 0 && blocos[i].blocosYPos >= 0)
      preso = preso
        || blocos[i].blocosYPos + 1 >= jogo.alturaToda
        || pecas[blocos[i].blocosXPos][blocos[i].blocosYPos + 1];
  }
  return preso;
}

void fixarPeca(JogoClass jogo) {
  PecaClass peca = jogo.pecaACair;  
  if (peca == null)
    return;
  
  BlocosClass[] blocos = peca.blocos;
  
  for (int i = 0; i < blocosCont; i++) {
    if (blocos[i].blocosYPos >= 0)
      jogo.peca[blocos[i].blocosXPos][blocos[i].blocosYPos] = true;
  }
  jogo.pecaACair = null;
}

//APAGAR LINHAS COMPLETAS
void apagarLinhasCompletas(JogoClass jogo) {
  
//PERCORRE TODAS AS LINHAS
//y = LINHA QUE ESTÁ A SER VERIFICADA SE PODE SER APAGADA
 for (int y = jogo.alturaToda - 1; y >= 0;) {
   
   boolean apagavel = true;
   
//PERCORRE TODAS AS PEÇAS DA LINHA
   for (int x = 0; x < jogo.larguraToda; x++)
     apagavel = apagavel && jogo.peca[x][y];
     
//SE ESTIVER APTA PARA SER APAGADA
   if (apagavel) {
     
//PERCORRE TODAS AS LINHAS ACIMA DA QUE ESTÁ APTA PARA SER APAGADA E MOVE A PEÇA (x,y2) PARA A LINHA DE BAIXO
//y2 = LINHAS ACIMA DA VERIFICADA
//x = TODAS AS COLUNAS
     for (int y2 = y - 1; y2 >= 0; y2--)
       for (int x = 0; x < jogo.larguraToda; x++)
         jogo.peca[x][y2 + 1] = jogo.peca[x][y2];
         
//LIMPA A LINHA DE CIMA
     for (int x = 0; x < jogo.larguraToda; x++)
       jogo.peca[x][0] = false;
       
//SE NÃO ESTIVER APTA PARA SER LIMPA, VERIFICA A PRÓXIMA LINHA
   } else {
     y--;
   }
 }
 jogo.precisoLimpar = false;
}

void permitirLimpar(JogoClass jogo) {
 jogo.precisoLimpar = true; 
}

//CRIAR UMA PEÇA ALEATÓRIA
void criarPecaRandom(JogoClass jogo) {
  int pecaTipo = int(random(0, pecasCont));
  int pecaDirecao = int(random(0, direcoesCont));
  int xPos = int(random(0, jogo.larguraToda));
  jogo.pecaACair = criarPeca(pecaTipo, pecaDirecao, xPos, -1, jogo.larguraToda);
}

boolean pecaPodeMover(JogoClass jogo, int moverDirecao) {
  PecaClass peca = jogo.pecaACair;
  if (peca == null)
    return false;
    
  boolean podeMover = true;
  for (int i = 0; i < blocosCont; i++) {
    int XPosDesejado = peca.blocos[i].blocosXPos + moverDirecao;
    int YPosDesejado = peca.blocos[i].blocosYPos;

//SE ELE MOVER PARA A ESQUERDA
    if (moverDirecao == moverEsquerda) {
      
//VERIFICA SE NÃO ESTÁ A TENTAR MOVER PARA DEPOIS DO LIMITE ESQUERDO
      podeMover = podeMover && XPosDesejado >= 0;
    } else {
      
//VERIFICA SE NÃO ESTÁ A TENTAR MOVER PARA DEPOIS DO LIMITE DIREITA
      podeMover = podeMover && XPosDesejado < jogo.larguraToda;
    }
    
//VERIFICA SE A PEÇA ESTÁ DENTRO DO LIMITE SUPERIOR E INFERIOR            
    if ((YPosDesejado >= 0) && (YPosDesejado < jogo.alturaToda))
    
//VERIFICA SE A POSIÇÃO DESEJADA JÁ ESTÁ OCUPADA POR OUTROS BLOCOS
      podeMover = podeMover && !(jogo.peca[XPosDesejado][YPosDesejado]);
  }
  return podeMover;
}

void moverPeca(JogoClass jogo, int moverDirecao) {
  if (pecaPodeMover(jogo, moverDirecao))
    moverXPeca(jogo.pecaACair, moverDirecao);
}

void descerRapido(JogoClass jogo) {
  if (pecaEstaPresa(jogo)) {
    fixarPeca(jogo);
    permitirLimpar(jogo);
    criarPecaRandom(jogo);
  } else {
    fazPecaCair(jogo.pecaACair);
  }
}

void rodar(JogoClass jogo) {
  PecaClass peca = jogo.pecaACair;
  PecaClass rodada = criarPeca(peca.tipo, direcaoRodar(peca.direcao), peca.xPos, peca.yPos, jogo.larguraToda);
  jogo.pecaACair = rodada;
}

JogoClass jogoUpdate(JogoClass jogo) {
  JogoClass jogoAtual = jogo;
  if (jogoAtual.precisoLimpar) {
    apagarLinhasCompletas(jogoAtual);
  } else if (jogoAtual.pecaACair != null) {
    descerRapido(jogoAtual);
  }
  return jogoAtual;
}

boolean gameOver(JogoClass jogo) {
  for (int i = 0; i < jogo.larguraToda; i++)
    if (jogo.peca[i][0])
      return true;
  return false;
}
