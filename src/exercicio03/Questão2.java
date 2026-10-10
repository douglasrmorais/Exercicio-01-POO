package exercicio03;
import java.util.Arrays;
import java.util.Scanner;
public class Questão2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] numeros = new int[6];
            int qtd = 0;

            while (qtd < 6) {
                System.out.print("Digite o número " + (qtd + 1) + " (1 a 60): ");
                int n = sc.nextInt();

                if (n < 1 || n > 60) {
                    System.out.println("Número inválido! Deve estar entre 1 e 60.");
                    continue;
                }

                boolean repetido = false;
                for (int i = 0; i < qtd; i++) {
                    if (numeros[i] == n) {
                        repetido = true;
                        break;
                    }
                }

                if (repetido) {
                    System.out.println("Número já informado! Escolha outro.");
                    continue;
                }

                numeros[qtd++] = n;
            }

            Arrays.sort(numeros);
            System.out.println("Números ordenados: " + Arrays.toString(numeros));
            sc.close();
        }
    }

