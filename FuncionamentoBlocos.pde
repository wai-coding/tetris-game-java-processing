BlocosClass[] obterBlocos(PecaClass peca) {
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
void fazPecaCair(PecaClass peca) {
  peca.yPos += 1;
  for (int i = 0; i < blocosCont; i++) {
   peca.blocos[i].blocosYPos += 1;
  }
}

//MOVE OS BLOCOS PARA O LUGAR ONDE A PEÇA ESTÁ
void organizarNovaPeca(PecaClass peca, int larguraToda) {
  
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
PecaClass criarPeca(int tipo, int direcao, int xPos, int yPos, int larguraToda) {
  PecaClass peca = new PecaClass(tipo, xPos, yPos, direcao); //CRIA A PEÇA
  peca.blocos = obterBlocos(peca); //CRIA OS BLOCOS DA PEÇA
  organizarNovaPeca(peca, larguraToda); //MOVE OS BLOCOS PARA A PEÇA
  return peca;
}

void moverXPeca(PecaClass peca, int distancia) {
  for (int i = 0; i < blocosCont; i++) {
    peca.blocos[i].blocosXPos = peca.blocos[i].blocosXPos + distancia;
  }  
  peca.xPos += distancia;
}

int direcaoRodar(int direcaoAnterior) {
  if (direcaoAnterior < direcoesCont - 1)
    return direcaoAnterior + 1;
  return 0;
}
