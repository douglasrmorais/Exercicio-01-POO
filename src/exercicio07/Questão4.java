package exercicio07;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Questão4 {

    public class AcessoArray {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] numeros = new int[5];

            try {
                for (int i = 0; i < numeros.length; i++) {
                    System.out.print("Digite o número " + (i + 1) + ": ");
                    numeros[i] = sc.nextInt();
                }

                System.out.print("Digite o índice que deseja acessar (0 a 4): ");
                int indice = sc.nextInt();

                System.out.println("Valor no índice " + indice + ": " + numeros[indice]);

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro: índice inválido! Use um valor entre 0 e "
                        + (numeros.length - 1) + ".");
            } catch (InputMismatchException e) {
                System.out.println("Erro: digite apenas números inteiros.");
            } finally {
                sc.close();
            }
        }
    }
}
