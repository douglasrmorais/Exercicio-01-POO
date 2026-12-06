package exercicio07;

public class Questão1 {

    /*

    Hierarquia das exceções

    Object
     └── Throwable
          ├── Error
          └── Exception
               ├── IOException, SQLException, ... (checked)
               └── RuntimeException
                    ├── NullPointerException
                    ├── ArrayIndexOutOfBoundsException
                    └── IllegalArgumentException ... (unchecked)

 Throwable: classe raiz de tudo que pode ser lançado com throw ou capturado com catch.
 Só objetos Throwable podem ser lançados.

 Error: problemas graves da JVM ou do ambiente (OutOfMemoryError, StackOverflowError).
 São unchecked, e normalmente a aplicação não deve tentar tratá-los.

 Exception: condições que a aplicação pode e deve tratar. As que não descendem de RuntimeException são checked:
 o compilador obriga a usar try/catch ou throws (ex.: IOException).

 RuntimeException: subclasse de Exception para erros de programação ou uso indevido
 (NullPointerException, ArithmeticException). São unchecked: o compilador não obriga a tratá-las.

    */
}
