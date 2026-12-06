package exercicio07;

public class Questão3 {

    /*

    Multi-catch (Java 7)

    Permite capturar vários tipos de exceção em um único catch, separados por |:

    Exemplo:
    java
    try {
        // código
    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
        System.out.println("Erro: " + e.getMessage());
    }

    Principal cuidado: os tipos não podem ter relação de herança entre si (um não pode ser subclasse do outro),
    senão há erro de compilação. Por exemplo, catch (IOException | Exception e) não compila. Além disso, a variável
    e é implicitamente final, não podendo ser reatribuída.

     */
}
