import processing.core.*; 
import processing.data.*; 
import processing.event.*; 
import processing.opengl.*; 

import java.util.HashMap; 
import java.util.ArrayList; 
import java.io.File; 
import java.io.BufferedReader; 
import java.io.PrintWriter; 
import java.io.InputStream; 
import java.io.OutputStream; 
import java.io.IOException; 

public class Tetris_v3 extends PApplet {

//boolean - CONDIÇÃO APENAS É VERDADEIRA OU FALSA
//final - VALORES CONSTANTES
//max - DETERMINA O MAIOR VALOR E RETORNA ESSE VALOR

int w = 20; //LARGURA DO JOGO
int h = 20; //ALTURA DO JOGO
int frames = 30; //EM SEGUNDOS
float limiteDoContador = frames / 5; //TEMPO QUE AS PEÇAS DEMORAM A MOVER UMA UNIDADE VERTICAL
float contadorUpdate = 0; //CONTA ATÉ AO LIMITE
JogoClass jogo;

public void setup() {
  
  frameRate(frames);  
  jogo = new JogoClass(w, h);
  criarPecaRandom(jogo);
}

public void draw() {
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
public void keyPressed() {
    switch (keyCode) {
      case LEFT:  moverPeca(jogo, moverEsquerda);   break;
      case RIGHT: moverPeca(jogo, moverDireita);    break;
      case DOWN:  descerRapido(jogo);               break;
      case UP:    rodar(jogo);                      break;
      case ESC:   exit();                           break;
      case 'R':   setup();                          break;
    }
  }
//PEÇAS
final int blocosCont = 4; //CADA PEÇA TEM 4 BLOCOS IGUAIS
final int pecasCont = 7; //7 PEÇAS DIFERENTES
final int direcoesCont = 4; //4 DIREÇÕES DIFERENTES

final int I = 0;
final int O = 1;
final int T = 2;
final int S = 3;
final int Z = 4;
final int J = 5;
final int L = 6;

final int cima = 0;
final int direita = 1;
final int baixo = 2;
final int esquerda = 3;

class BlocosClass {
  int blocosXPos;
  int blocosYPos;
  
  BlocosClass(int pecaXPos, int pecaYPos) {
   blocosXPos = pecaXPos;
   blocosYPos = pecaYPos;    
  }  
}

class PecaClass {
  int tipo;
  int xPos;
  int yPos;
  int direcao;
  BlocosClass[] blocos;
  
  PecaClass (int pecaTipo, int pecaXPos, int pecaYPos, int pecaDirecao) {
    tipo = pecaTipo;
    xPos = pecaXPos;
    yPos = pecaYPos;
    direcao = pecaDirecao;
  }
}
//DISPOSIÇÃO DOS BLOCOS
public BlocosClass[] obterPecaI(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  if ((direcao == direita) || (direcao == esquerda)) {
     blocos[0] = new BlocosClass(0,0);
     blocos[1] = new BlocosClass(1,0);
     blocos[2] = new BlocosClass(2,0);
     blocos[3] = new BlocosClass(3,0); 
  } else {
     blocos[0] = new BlocosClass(0,0);
     blocos[1] = new BlocosClass(0,1);
     blocos[2] = new BlocosClass(0,2);
     blocos[3] = new BlocosClass(0,3); 
  }
  return blocos;
}

public BlocosClass[] obterPecaO() {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  blocos[0] = new BlocosClass(0,0);
  blocos[1] = new BlocosClass(1,0);
  blocos[2] = new BlocosClass(0,1);
  blocos[3] = new BlocosClass(1,1); 
  return blocos;
}

public BlocosClass[] obterPecaT(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  switch (direcao) {
    case direita:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(2,0);
         blocos[3] = new BlocosClass(1,1);
         break;
    case baixo:
         blocos[0] = new BlocosClass(1,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(1,2);
         break;
    case esquerda:
         blocos[0] = new BlocosClass(1,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(2,1);
         break;
    case cima:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(0,2);
         break;
  }
  return blocos;
}

public BlocosClass[] obterPecaS(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  switch (direcao) {
    case direita:
    case esquerda:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(1,2);
         break;
    case baixo:
    case cima:
         blocos[0] = new BlocosClass(0,1);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(2,0);
         break;
  }
  return blocos;
}

public BlocosClass[] obterPecaZ(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  switch (direcao) {
    case direita:
    case esquerda:
         blocos[0] = new BlocosClass(1,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(0,2);
         break;
    case baixo:
    case cima:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(2,1);
         break;
  }
  return blocos;
}

public BlocosClass[] obterPecaJ(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  switch (direcao) {
    case direita:
         blocos[0] = new BlocosClass(1,0);
         blocos[1] = new BlocosClass(1,1);
         blocos[2] = new BlocosClass(0,2);
         blocos[3] = new BlocosClass(1,2);
         break;
    case baixo:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(2,1);
         break;
    case esquerda:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(0,1);
         blocos[3] = new BlocosClass(0,2);
         break;
    case cima:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(2,0);
         blocos[3] = new BlocosClass(2,1);
         break;
  }
  return blocos;
}

public BlocosClass[] obterPecaL(int direcao) {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  switch (direcao) {
    case direita:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(0,2);
         blocos[3] = new BlocosClass(1,2);
         break;
    case baixo:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(0,1);
         blocos[2] = new BlocosClass(1,0);
         blocos[3] = new BlocosClass(2,0);
         break;
    case esquerda:
         blocos[0] = new BlocosClass(0,0);
         blocos[1] = new BlocosClass(1,0);
         blocos[2] = new BlocosClass(1,1);
         blocos[3] = new BlocosClass(1,2);
         break;
    case cima:
         blocos[0] = new BlocosClass(0,1);
         blocos[1] = new BlocosClass(1,1);
         blocos[2] = new BlocosClass(2,0);
         blocos[3] = new BlocosClass(2,1);
         break;
  }
  return blocos;
}
public BlocosClass[] obterBlocos(PecaClass peca) {
  switch(peca.tipo) {
    case I: return obterPecaI(peca.direcao);
    case O: return obterPecaO();
    case T: return obterPecaT(peca.direcao);
    case S: return obterPecaS(peca.direcao);
    case Z: return obterPecaZ(peca.direcao);
    case J: return obterPecaJ(peca.direcao);
    case L: return obterPecaL(peca.direcao);
  }
    return obterPecaI(peca.direcao);
}

//MOVE O y DA PEÇA PARA BAIXO
public void fazPecaCair(PecaClass peca) {
  peca.yPos += 1;
  for (int i = 0; i < blocosCont; i++) {
   peca.blocos[i].blocosYPos += 1;
  }
}

//MOVE OS BLOCOS PARA O LUGAR ONDE A PEÇA ESTÁ
public void organizarNovaPeca(PecaClass peca, int larguraToda) {
  
  int arrastarXblocos = 0;
  int arrastarYblocos = 0;
  
  for (int i = 0; i < blocosCont; i++) {
    arrastarYblocos = max (peca.blocos[i].blocosYPos, arrastarYblocos);
    peca.blocos[i].blocosXPos = peca.blocos[i].blocosXPos + peca.xPos;
    peca.blocos[i].blocosYPos = peca.blocos[i].blocosYPos + peca.yPos;
   
    if (peca.blocos[i].blocosXPos >= larguraToda)
      arrastarXblocos = max(arrastarXblocos, peca.blocos[i].blocosXPos + 1 - larguraToda);
  }
//GARANTE QUE A NOVA PEÇA NÃO É MOSTRADA NO JOGO E NÃO PASSA O LIMITE HORIZONTAL
  for (int i = 0; i < blocosCont; i++) {
    peca.blocos[i].blocosXPos = peca.blocos[i].blocosXPos - arrastarXblocos;
    peca.blocos[i].blocosYPos = peca.blocos[i].blocosYPos - (1 + arrastarYblocos);
  }
}
//CRIAÇÃO DA PEÇA
public PecaClass criarPeca(int tipo, int direcao, int xPos, int yPos, int larguraToda) {
  PecaClass peca = new PecaClass(tipo, xPos, yPos, direcao); //CRIA A PEÇA
  peca.blocos = obterBlocos(peca); //CRIA OS BLOCOS DA PEÇA
  organizarNovaPeca(peca, larguraToda); //MOVE OS BLOCOS PARA A PEÇA
  return peca;
}

public void moverXPeca(PecaClass peca, int distancia) {
  for (int i = 0; i < blocosCont; i++) {
    peca.blocos[i].blocosXPos = peca.blocos[i].blocosXPos + distancia;
  }  
  peca.xPos += distancia;
}

public int direcaoRodar(int direcaoAnterior) {
  if (direcaoAnterior < direcoesCont - 1)
    return direcaoAnterior + 1;
  return 0;
}
class JogoClass {
  int larguraToda;
  int alturaToda;
  boolean[][] peca;
  PecaClass pecaACair;
  boolean precisoLimpar;
  
  JogoClass (int w, int h) {
    larguraToda = w;
    alturaToda = h;
    pecaACair = null;
    precisoLimpar = false;
    
    peca = new boolean[w][h]; //ARRAY DE 2 DIMENSÕES, SENDO 'W' O NÚMERO DE ARRAYS E O 'H' O NÚMERO DE VALORES (BOOLEAN) DENTRO DE CADA ARRAY
    for (int x = 0; x < w; x++)
      for (int y = 0; y < h; y++)
        peca[x][y] = false;
  }
}

final int pecaEscala = 32; //TAMANHO DOS BLOCOS

public void desenhaPecaFixa(int w, int h, boolean[][] pecas) {
  for (int x = 0; x < w; x++) {
    for (int y = 0; y < h; y++) {
      if (pecas[x][y]) {
        fill(0xff0B7925); //VERDE ESCURO
        rect(x*pecaEscala, y*pecaEscala, pecaEscala, pecaEscala);
      }
    }
  }
}

public void desenhaPecaACair(PecaClass peca)
{
  if (peca == null)
    return;
    
  BlocosClass[] blocos = peca.blocos;
  noStroke();
  fill(0xff0FB938); //VERDE CLARO
  
  for (int i = 0; i < blocosCont; i++)
    rect(blocos[i].blocosXPos*pecaEscala, blocos[i].blocosYPos*pecaEscala, pecaEscala, pecaEscala);
}

public void desenhaJogo(JogoClass jogo)
{
  desenhaPecaFixa(jogo.larguraToda, jogo.alturaToda, jogo.peca);
  desenhaPecaACair(jogo.pecaACair);
}
final int moverEsquerda = -1;
final int moverDireita = 1;

public boolean pecaEstaPresa(JogoClass jogo)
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

public void fixarPeca(JogoClass jogo) {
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
public void apagarLinhasCompletas(JogoClass jogo) {
  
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

public void permitirLimpar(JogoClass jogo) {
 jogo.precisoLimpar = true; 
}

//CRIAR UMA PEÇA ALEATÓRIA
public void criarPecaRandom(JogoClass jogo) {
  int pecaTipo = PApplet.parseInt(random(0, pecasCont));
  int pecaDirecao = PApplet.parseInt(random(0, direcoesCont));
  int xPos = PApplet.parseInt(random(0, jogo.larguraToda));
  jogo.pecaACair = criarPeca(pecaTipo, pecaDirecao, xPos, -1, jogo.larguraToda);
}

public boolean pecaPodeMover(JogoClass jogo, int moverDirecao) {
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

public void moverPeca(JogoClass jogo, int moverDirecao) {
  if (pecaPodeMover(jogo, moverDirecao))
    moverXPeca(jogo.pecaACair, moverDirecao);
}

public void descerRapido(JogoClass jogo) {
  if (pecaEstaPresa(jogo)) {
    fixarPeca(jogo);
    permitirLimpar(jogo);
    criarPecaRandom(jogo);
  } else {
    fazPecaCair(jogo.pecaACair);
  }
}

public void rodar(JogoClass jogo) {
  PecaClass peca = jogo.pecaACair;
  PecaClass rodada = criarPeca(peca.tipo, direcaoRodar(peca.direcao), peca.xPos, peca.yPos, jogo.larguraToda);
  jogo.pecaACair = rodada;
}

public JogoClass jogoUpdate(JogoClass jogo) {
  JogoClass jogoAtual = jogo;
  if (jogoAtual.precisoLimpar) {
    apagarLinhasCompletas(jogoAtual);
  } else if (jogoAtual.pecaACair != null) {
    descerRapido(jogoAtual);
  }
  return jogoAtual;
}

public boolean gameOver(JogoClass jogo) {
  for (int i = 0; i < jogo.larguraToda; i++)
    if (jogo.peca[i][0])
      return true;
  return false;
}
  public void settings() {  size(640, 640); }
  static public void main(String[] passedArgs) {
    String[] appletArgs = new String[] { "Tetris_v3" };
    if (passedArgs != null) {
      PApplet.main(concat(appletArgs, passedArgs));
    } else {
      PApplet.main(appletArgs);
    }
  }
}
