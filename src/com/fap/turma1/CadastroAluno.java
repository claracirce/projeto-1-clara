package com.fap.turma1;

public class CadastroAluno {
    String nome;
    String email;
    int idade;

    void listarInformacoesAluno() {
        System.out.printf("Nome do Aluno! " + nome);
        System.out.printf("Email do Aluno! " + email);
        System.out.printf("Idade do Aluno! " + idade);
    }
}
