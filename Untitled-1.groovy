
Início
//Obter Dados Atuais:
LER Temperatura_Atual()

LER Condicao_Climatica ()

// Avaliar Clima:
SE (Temperatura_Atual < 10 graus){
  Clima_Frio = Verdadeiro
{
SENÃO SE(Temperatura_Atual > 25 graus){
  Clima_Quente = Verdadeiro
}
SENÃO{
  Clima_Amigavel = Verdadeiro
}

SE (Condicao_Climatica é "chuva" ){
  Clima_Chuva = Verdadeiro
}

//Selecionar Camada Base:
SE(Clima_Frio) {
  Sugerir "Camisa de manga longa / Blusa de lã"
}
SENÃO SE(Clima_Quente){
  Sugerir "Camiseta / Regata"
}
SENÃO {
  Sugerir "Camisa / Blusa de manga curta"
}

// Selecionar Camada Adicional/Acessórios:
SE (Clima_Frio){
  Sugerir "Casaco pesado / Jaqueta"
} 
SENÃO SE (Clima_Amigavel){
  Sugerir "Cardigã / Jaqueta leve"
} 

SE(Clima_Chuva){
  Sugerir "Guarda-chuva / Capa de chuva" 
} 
SENÃO{
   Sugerir "Tênis / Sapatos casuais"
}

Exibir Sugestão de Roupa.
Fim