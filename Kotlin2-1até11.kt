//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    // exercício 1

    println("Digite o primeiro número: ")
    var n1 = readln().toDouble()

    println("Digite o primeiro número: ")
    var n2 = readln().toDouble()


    if (n1 > n2)
    {println("O maior número é: $n1")}

    else
    {println("O maior número é: $n2")}

    (exercicio2())
}

fun exercicio2() {

    println("Digite o primeiro número: ")
    var n1 = readln().toDouble()

    println("Digite o segundo número: ")
    var n2 = readln().toDouble()

    println("Digite o terceiro número: ")
    var n3 = readln().toDouble()

    if (n1 > n2 && n1 > n3)
    {println("O maior número é: $n1")}

    else if (n2 > n1 && n2 > n3 )
    {println("O maior número é: $n2")}

    else
    {println("O maior número é: $n3")}

    (exercicio3())
}

fun exercicio3() {

    println("Digite o primeiro número: ")
    var n1 = readln().toDouble()



    println("Digite o segundo número: ")
    var n2 = readln().toDouble()

    while ( n2 == n1)
    { println("Escreva outro número: ")
        n2 = readln().toDouble() }




    println("Digite o terceiro número: ")
    var n3 = readln().toDouble()

    while ( n3 == n2)
    { println("Escreva outro número: ")
        n3 = readln().toDouble() }



    if (n1 > n2 && n1 > n3)
    {println("O maior número é: $n1")}

    else if (n2 > n1 && n2 > n3 )
    {println("O maior número é: $n2")}

    else
    {println("O maior número é: $n3")}
    (exercicio4())
}

fun exercicio4() {

    println("Digite o primeiro número: ")
    var n1 = readln().toDouble()


    println("Digite o segundo número: ")
    var n2 = readln().toDouble()


    println("Digite o terceiro número: ")
    var n3 = readln().toDouble()


    var soma = 0.0

    if (n1 < n2 && n1 < n3)
    { soma = soma + n1 }

    else if (n2 < n1 && n2 < n3)
    { soma = soma + n2 }

    else
    { soma = soma + n3 }

    var resultado = (n1 + n2 + n3) - soma

    println("A soma dos maiores números é: $resultado")

    (exercicio5())
}

fun exercicio5(){


    println("Digite um valor: ")
    var n1 = readln().toDouble()

    println("Digite um valor: ")
    var n2 = readln().toDouble()

    println("Digite um valor: ")
    var n3 = readln().toDouble()

    println("Digite um valor: ")
    var n4 = readln().toDouble()

    println("Digite um valor: ")
    var n5 = readln().toDouble()

    println("Digite um valor: ")
    var n6 = readln().toDouble()

    println(" Os números são: $n1, $n2, $n3, $n4, $n5, $n6")

    var soma = (n1 + n2 + n3 + n4 + n5 + n6)

    println("A soma de todos os números são: $soma")

    var media = soma / 6
    println("A média aritmética é: $media")

    exercicio6()
}

fun exercicio6() {

    println("Digite um valor: ")
    var n1 = readln().toDouble()

    println("Digite um valor: ")
    var n2 = readln().toDouble()

    println("Digite um valor: ")
    var n3 = readln().toDouble()

    println("Digite um valor: ")
    var n4 = readln().toDouble()

    println("O primeiro número é: $n1 ")
    println("O último número é: $n4")


    if (n1 > n2 && n1 > n3 && n1 > n4)
    { println(" O maior número é $n1") }

    else if (n2 > n1 && n2 > n3 && n2 > n4)
    { println(" O maior número é $n2") }

    else if (n3 > n1 && n3 > n2 && n3 > n4)
    { println(" O maior número é $n3") }

    else { println("O maior número é: $n4")}

    exercicio7() }

fun exercicio7(){

    println("Digite um valor: ")
    var n1 = readln().toDouble()

    println("Digite um valor: ")
    var n2 = readln().toDouble()

    println("Digite um valor: ")
    var n3 = readln().toDouble()

    println("Digite um valor: ")
    var n4 = readln().toDouble()

    println("Digite um valor: ")
    var n5 = readln().toDouble()

    println("Digite um valor: ")
    var n6 = readln().toDouble()

    var contador = 0.0
    if (n1 < 72.0){
        contador = contador + n1
    }

    else if (n2 < 72.0){
        contador = contador + n2
    }


    else if (n3 < 72.0){
        contador = contador + n3
    }


    else if (n4 < 72.0){
        contador = contador + n4
    }


    else if (n5 < 72.0){
        contador = contador + n5
    }


    else if (n6 < 72.0){
        contador = contador + n6
    }


    println("Os valores são: $n1, $n2, $n3, $n4,$n4, $n5 e $n6")

    println("A soma dos valores menores que 72 é: $contador ")

    exercicio8()
}

fun exercicio8(){

    println("Digite o primeiro valor: ")
    var n1 = readln().toDouble()

    println("Digite o segundo valor: ")
    var n2 = readln().toDouble()

    println("Digite o terceiro valor: ")
    var n3 = readln().toDouble()

    println("Digite o quarto e último valor: ")
    var n4 = readln().toDouble()


    if (n1 > 10 && n1 < 0 )
    { n1 = 0.0 }

    if (n2 > 10 && n2 < 0 )
    { n2 = 0.0 }

    if (n3 > 10 && n3 < 0 )
    { n3 = 0.0 }

    if (n4 > 10 && n4 < 0 )
    { n4 = 0.0 }


    val resultado = (n1 + n2 + n3 + n4) / 4

    if (resultado > 5) { println("Você passou no teste!")}

    else { println("Você não passou no teste. Tente novamente!") }

    exercicio9()
}

fun exercicio9(){

    println("Digite o ano do seu nascimento: ")
    var ano_de_nascimento = readln().toDouble()

    if (ano_de_nascimento <= 2010)
    { println("Você poderá votar esse ano!") }

    else { println("Você não poderá votar esse ano!") }

    exercicio10()
}

fun exercicio10(){

    println("Digite sua altura: ")
    val altura = readln().toDouble()

    println("Digite seu gênero ( 1: feminino - 2: masculino )")
    val genero = readln().toInt()

    if (genero == 1)

    { val peso1 = (62.1 * altura) - 44.7
        println("O seu peso ideal é: $peso1 kg.") }

    else if (genero == 2)
    { val peso2 = (72.7 * altura) - 58
        println("O seu peso ideal é: $peso2 kg.") }

    exercicio11()
}

fun exercicio11(){

    println("Digite o primeiro número: ")
    var n1 = readln().toDouble()

    println("Digite o segundo número: ")
    var n2 = readln().toDouble()

    println("Escolha uma operação matemática: 1. Adição - 2. Subtração - 3. Divisão - 4. Multiplicação)")
    var equacao = readln().toInt()


    if (equacao == 1)
    { var resultado1 = n1 + n2
        println("O resultado da soma dos números informados é: $resultado1") }

    else if(equacao == 2)
    { var resultado2 = n1 - n2
        println("O resultado da subtração dos números informados é: $resultado2") }

    else if (equacao == 3)
    { var  resultado3 = n1 / n2
        println("O resultado da divisão dos números informados é: $resultado3") }

    else if (equacao == 4 )
    { var resultado4 = n1 * n2
        println("O resultado da multiplicação dos números informados é: $resultado4") }
}