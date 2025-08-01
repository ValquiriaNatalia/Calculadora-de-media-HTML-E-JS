
function apertarBotao(){ 
  /// aqui eu estou pegando as informações do campo que foi definido no html atráves do id
  let campo01 = document.getElementById("campo-nota-1")
  let campo02 = document.getElementById("campo-nota-2")
  let campo03 = document.getElementById("campo-nota-3")
  let campo04 = document.getElementById("campo-nota-4")
  let campoResultado = document.getElementById("campo-resultado")
  let campoDoAluno = document.getElementById("campo-aluno")
  let campoSituacao = document.getElementById("campo-situacao")
    

  // aqui eu estou convertendo de texto para numero
  let nota1 = Number(campo01.value)
  let nota2 = Number(campo02.value)
  let nota3 = Number(campo03.value)
  let nota4 = Number(campo04.value)


  // aqui estou somando todas as notas 
  let soma = nota1 + nota2 + nota3 + nota4

  //aqui estou dividindo a soma por 04 para dar a media 
  let media = soma / 4
  let aluno = campoDoAluno.value

  if(media > 6){
    alert (aluno + " você foi aprovado com a média: " + media)
    campoResultado.value = media
    campoSituacao.value = "Aprovado"
  }
  else{
    alert("você foi reprovado com a média : " + media )
    campoSituacao.value = "Reprovado"
    campoResultado.value = media
  }
      
}
