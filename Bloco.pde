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
