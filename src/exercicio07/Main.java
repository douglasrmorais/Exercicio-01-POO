package exercicio07;

public class Main {
        public static void main(String[] args) {
            try {
                Questão5.Pessoa p1 = new Questão5.Pessoa(25);
                System.out.println("Idade válida: " + p1.getIdade());

                Questão5.Pessoa p2 = new Questão5.Pessoa(200); // lança exceção
                System.out.println("Não chega aqui.");
            } catch (Questão5.IdadeInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

}
