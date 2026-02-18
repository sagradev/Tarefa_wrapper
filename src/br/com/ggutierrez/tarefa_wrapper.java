package br.com.ggutierrez;

import java.util.Scanner;
public class tarefa_wrapper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();
        Integer numeroWrapper = Integer.valueOf(numero);
        System.out.println("Número como wrapper: " + numeroWrapper);
        sc.close();
    }
}
