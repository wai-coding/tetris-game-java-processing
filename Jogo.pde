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

void desenhaPecaFixa(int w, int h, boolean[][] pecas) {
  for (int x = 0; x < w; x++) {
    for (int y = 0; y < h; y++) {
      if (pecas[x][y]) {
        fill(#0B7925); //VERDE ESCURO
        rect(x*pecaEscala, y*pecaEscala, pecaEscala, pecaEscala);
      }
    }
  }
}

void desenhaPecaACair(PecaClass peca)
{
  if (peca == null)
    return;
    
  BlocosClass[] blocos = peca.blocos;
  noStroke();
  fill(#0FB938); //VERDE CLARO
  
  for (int i = 0; i < blocosCont; i++)
    rect(blocos[i].blocosXPos*pecaEscala, blocos[i].blocosYPos*pecaEscala, pecaEscala, pecaEscala);
}

void desenhaJogo(JogoClass jogo)
{
  desenhaPecaFixa(jogo.larguraToda, jogo.alturaToda, jogo.peca);
  desenhaPecaACair(jogo.pecaACair);
}
