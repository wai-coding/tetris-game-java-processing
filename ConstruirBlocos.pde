//DISPOSIÇÃO DOS BLOCOS
BlocosClass[] obterPecaI(int direcao) {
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

BlocosClass[] obterPecaO() {
  BlocosClass[] blocos = new BlocosClass[blocosCont];
  blocos[0] = new BlocosClass(0,0);
  blocos[1] = new BlocosClass(1,0);
  blocos[2] = new BlocosClass(0,1);
  blocos[3] = new BlocosClass(1,1); 
  return blocos;
}

BlocosClass[] obterPecaT(int direcao) {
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

BlocosClass[] obterPecaS(int direcao) {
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

BlocosClass[] obterPecaZ(int direcao) {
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

BlocosClass[] obterPecaJ(int direcao) {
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

BlocosClass[] obterPecaL(int direcao) {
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
