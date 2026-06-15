package com.fap.turma1;

public class Main {
    public static void main(String[] args) {
        CadastroAluno aluno1 = new CadastroAluno();
        aluno1.nome = "Kat";
        aluno1.email= "Kat.com";
        aluno1.idade = 34;

        CadastroAluno aluno2 = new CadastroAluno();
        aluno2.nome = "Ana";
        aluno2.email = "Ana.com";
        aluno2.idade = 19;

        aluno1.listarInformacoesAluno();
        aluno2.listarInformacoesAluno();
   }
}

