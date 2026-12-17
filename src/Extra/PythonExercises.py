import math

def Calculadora():
    operacao = int(input("Escolha a operação: " \
    "\n1 - Adição" \
    "\n2 - Subtração" \
    "\n3 - Multiplicação" \
    "\n4 - Divisão"))
    if(operacao >= 1 and operacao <=4):
        num1 = float(input("Digite o primeiro número:"))
        num2 = float(input("Digite o segundo número:" ))
        if (operacao == 1):
            print("Resultado: ", num1 + num2)
        elif (operacao == 2):
            print("Resultado: ", num1 - num2)
        elif (operacao == 3):
            print("Resultado: ", num1 * num2)
        elif (operacao == 4):
            print("Resultado: ", num1 / num2)
    else:
        print("Não deu certo")

def IMC():
    peso = float(input("Informe seu peso: "))
    altura = float(input("Informe sua altura em metros: "))
    if (altura**2 != 0):
        resultado = peso / altura**2
        print("Seu IMC é ", resultado)
    else:
        print("Divisão por 0!")

def Tabuada():
    num1 = int(input("Digite um número: "))
    print("Tabuada: ")
    for i in range(1, 11):
        print (num1, " x ", i, " = ", num1 * i)

def CalcularCirc(raio):
    if (raio >= 0.0):
        area = math.pi * (raio**2)
        print("Area do círculo: ", area)
    else:
        print("O valor do raio deve ser positivo")

def imparPar(num):
    if (num%2 == 0):
        print("É par")
    else:
        print("É impar")

def mediaAluno(nota1, nota2, nota3):
    media = (nota1 + nota2 + nota3)/3.0
    if (media >= 7.0):
        print("Aprovado com nota: ", media)
    if (media < 7 and media>=3.5):
        notaP4 = float(input("Nota do exame final: "))
        media = ((media * 4) + (notaP4 * 6 )) / 10
        if (media >= 5):
            print("Aprovado com nota: ", media)
        else:
            print("REPROVADO")

def delta(a, b, c):
    return (b**2) - (4 * a * c)

def equacao2Grau(a, b, c):
    deltaValor = delta(a, b, c)
    raiz1 = (-b + math.sqrt(deltaValor)) / (2 * a)
    raiz2 = (-b - math.sqrt(deltaValor)) / (2 * a)
    print("Raizes: ", raiz1, "e", raiz2)

equacao2Grau(1, -5, 6)