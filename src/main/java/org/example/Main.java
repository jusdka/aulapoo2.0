import java.util.Scanner;

class Aluno{
    String nome;
    String dataNascimento;
    int idade;
}

public class Main{
    public static void main(String[] args){
        Aluno aluno = new Aluno();

        aluno.nome = "Andreina";
        aluno.dataNascimento = "06/07/2001";
        aluno.idade = 24;

        System.out.println("A aluna nova é " + aluno.nome + " que nasceu em " + aluno.dataNascimento + "e tem " + aluno.idade + " anos.");
    }
}