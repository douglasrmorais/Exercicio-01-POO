package exercicio03;
import java.util.Arrays;
import java.util.Scanner;

public class Questão3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Informe o valor de n: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("n deve ser maior que zero.");
                return;
            }

            long[] fib = new long[n];
            fib[0] = 0;
            if (n > 1) fib[1] = 1;
            for (int i = 2; i < n; i++) {
                fib[i] = fib[i - 1] + fib[i - 2];
            }

            System.out.println(Arrays.toString(fib));
            sc.close();
        }
    }

