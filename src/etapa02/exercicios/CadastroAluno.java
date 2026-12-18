package etapa02.exercicios;

import java.util.Scanner;

public class CadastroAluno {
    public static void main(String[] args){
        Scanner teclado  = new Scanner(System.in);
        System.out.println("Digite o nome do aluno");
        String nome = teclado.nextLine();
        System.out.println("Digite a nota do aluno");
        float nota = teclado.nextFloat();
        System.out.println("Digite a idade do aluno");
        int idade = teclado.nextInt();
        System.out.println("Digite a inicial do aluno");
        char inicial = teclado.next().charAt(0);
        System.out.println("Digite true se o cadastro do aluno esta ativo e false caso não esteja");
        boolean ativo = teclado.nextBoolean();
        System.out.printf("O nome do alumo é: %s \n", nome);
        System.out.printf("A nota do alumo é: %.2f \n", nota);
        System.out.printf("A idade do aluno é: %d \n", idade);
        System.out.printf("A inicial do alumo é: %c\n", inicial);
        System.out.printf("O cadastro do do alumo esta ativo: %b", ativo);


    }
}
