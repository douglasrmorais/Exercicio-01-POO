package exercicio03;

public class Questao1Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Ana", "2024001");
        double[] notasAna = {8.0, 7.5, 9.0, 6.5};
        for (double n : notasAna) a1.cadastrarNota(n);

        Aluno a2 = new Aluno("Bruno", "2024002");
        double[] notasBruno = {5.0, 6.0, 4.5, 7.0};
        for (double n : notasBruno) a2.cadastrarNota(n);

        Aluno a3 = new Aluno("Carla", "2024003");
        double[] notasCarla = {7.0, 7.0, 7.0, 7.0};
        for (double n : notasCarla) a3.cadastrarNota(n);

        Turma turma = new Turma(30);
        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);
        turma.adicionarAluno(a3);

        turma.listarAprovados();
        turma.listarReprovados();
    }
}
