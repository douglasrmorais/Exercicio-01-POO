package exercicio03;

public class Aluno {
        private String nome;
        private String matricula;
        private double[] notas = new double[4];
        private int qtdNotas = 0;

        public Aluno(String nome, String matricula) {
            this.nome = nome;
            this.matricula = matricula;
        }

        // Cadastra uma nota
        public boolean cadastrarNota(double nota) {
            if (qtdNotas >= notas.length || nota < 0 || nota > 10) {
                return false;
            }
            notas[qtdNotas++] = nota;
            return true;
        }

        public double calcularMedia() {
            if (qtdNotas == 0) return 0;
            double soma = 0;
            for (int i = 0; i < qtdNotas; i++) {
                soma += notas[i];
            }
            return soma / qtdNotas;
        }

        public boolean estaAprovado() {
            return calcularMedia() >= 7.0;
        }

        public String getNome() { return nome; }
        public String getMatricula() { return matricula; }

        @Override
        public String toString() {
            return String.format("%s (matrícula %s) - média: %.2f", nome, matricula, calcularMedia());
        }
    }

