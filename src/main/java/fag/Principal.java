package main.java.fag;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("=== ATIVIDADE JAVA BÁSICO - 10 QUESTÕES ===\n");

        // Executar todas as questões
        questao1_Scanner(scan);
        questao2_Print();
        questao3_For();
        questao4_If(scan);
        questao5_While(scan);
        questao6_Metodos();
        questao7_ScannerIf(scan);
        questao8_ForPrint();
        questao9_WhileScanner(scan);
        questao10_MetodosFor();

        scan.close();
    }

    // ========================================
    // QUESTÃO 1 - SCANNER (Entrada de Dados)
    // ========================================
    public static void questao1_Scanner(Scanner scan) {
        String name = scan.nextLine();
        int idade = scan.nextInt();
        System.out.println("Olá " + name + "! Você tem " + idade + " anos. Seja bem-vindo(a)!");
    }

    // ========================================
    // QUESTÃO 2 - PRINT (Saída de Dados)
    // ========================================
    public static void questao2_Print() {
        for (int x = 1; x <= 10; x++) {
            System.out.println("5 x " + x + " = " + x * 5);
        }
    }

    // ========================================
    // QUESTÃO 3 - FOR (Laço de Repetição)
    // ========================================
    public static void questao3_For() {
        int i = 0;
        for (int x = 1; x <= 100; x++) {
            i = i + x;
        }
        System.out.println(i);
    }

    // ========================================
    // QUESTÃO 4 - IF (Estrutura Condicional)
    // ========================================
    public static void questao4_If(Scanner scan) {
        float nota = scan.nextFloat();
        if (nota >= 7) {
            System.out.println("Parabéns! Você foi APROVADO!");
        } else if (nota >= 4 && nota < 7) {
            System.out.println("Você está em RECUPERAÇÃO. Estude mais!");
        } else if (nota < 4) {
            System.out.println("Infelizmente você foi REPROVADO. Tente novamente!");
        }
    }

    // ========================================
    // QUESTÃO 5 - WHILE (Laço de Repetição)
    // ========================================
    public static void questao5_While(Scanner scan) {
        System.out.println("Digite números inteiros (digite 0 para parar):");
        // SEU CÓDIGO AQUI
        System.out.println();
    }

    // ========================================
    // QUESTÃO 6 - MÉTODOS (Função)
    // ========================================
    public static void questao6_Metodos() {
        System.out.println("=== QUESTÃO 6 - MÉTODOS ===");
        // SEU CÓDIGO AQUI
        System.out.println();
    }

    // ========================================
    // QUESTÃO 7 - SCANNER + IF
    // ========================================
    public static void questao7_ScannerIf(Scanner scan) {
        System.out.println("=== QUESTÃO 7 - SCANNER + IF ===");
        System.out.println("Digite um número inteiro:");
        // SEU CÓDIGO AQUI
        System.out.println();
    }

    // ========================================
    // QUESTÃO 8 - FOR + PRINT
    // ========================================
    public static void questao8_ForPrint() {
        System.out.println("=== QUESTÃO 8 - FOR + PRINT ===");
        // SEU CÓDIGO AQUI
        System.out.println();
    }

    // ========================================
    // QUESTÃO 9 - WHILE + SCANNER
    // ========================================
    public static void questao9_WhileScanner(Scanner scan) {
        System.out.println("=== QUESTÃO 9 - WHILE + SCANNER ===");
        System.out.println("Digite números (digite um número negativo para parar):");
        // SEU CÓDIGO AQUI
        System.out.println();
    }

    // ========================================
    // QUESTÃO 10 - MÉTODOS + FOR
    // ========================================
    public static void questao10_MetodosFor() {
        System.out.println("=== QUESTÃO 10 - MÉTODOS + FOR ===");

        int numero1 = 5;
        int numero2 = 7;

        System.out.println("Fatorial de " + numero1 + " = " + calcularFatorial(numero1));
        System.out.println("Fatorial de " + numero2 + " = " + calcularFatorial(numero2));

        System.out.println();
    }

    // ========================================
    // MÉTODO PARA QUESTÃO 6
    // ========================================
    public static int encontrarMaior(int a, int b) {
        // SEU CÓDIGO AQUI
        return 0; // Remova esta linha e implemente a lógica
    }

    // ========================================
    // MÉTODO PARA QUESTÃO 10
    // ========================================
    public static long calcularFatorial(int n) {
        long fatorial = 1;
        for (int i = 1; i <= n; i++) {
            fatorial *= i; // multiplicando de 1 até n
        }
        return fatorial;
    }
}
