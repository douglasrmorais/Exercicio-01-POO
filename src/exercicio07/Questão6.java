package exercicio07;

public class Questão6 {

    public class RelancarExcecao {

        static void dividir(int a, int b) {
            try {
                System.out.println("Resultado: " + (a / b));
            } catch (ArithmeticException e) {
                // encapsula a original como causa
                throw new IllegalStateException("Falha ao executar a divisão", e);
            }
        }

        public static void main(String[] args) {
            try {
                dividir(10, 0);
            } catch (IllegalStateException e) {
                System.out.println("Exceção capturada: " + e.getMessage());

                Throwable causa = e.getCause(); // acessa a causa original
                System.out.println("Causa: " + causa);
                System.out.println("Tipo da causa: " + causa.getClass().getName());
                System.out.println("Mensagem da causa: " + causa.getMessage());
            }
        }
    }
}
