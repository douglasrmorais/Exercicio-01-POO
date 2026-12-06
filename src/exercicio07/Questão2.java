package exercicio07;

public class Questão2 {

    /*

    try-with-resources

     É um try que declara recursos entre parênteses. Ao terminar o bloco (com sucesso ou com exceção),
     os recursos são fechados automaticamente, na ordem inversa da declaração.

    Exemplo:
    java
    try (BufferedReader br = new BufferedReader(new FileReader("arquivo.txt"))) {
        System.out.println(br.readLine());
    } catch (IOException e) {
        System.out.println("Erro: " + e.getMessage());
    }

    Quando usar: sempre que trabalhar com recursos que precisam ser fechados
    (arquivos, streams, conexões de banco, sockets, Scanner), evitando o finally com close() manual
    e vazamento de recursos.

    Interfaces compatíveis: a classe do recurso deve implementar java.lang.AutoCloseable
    (método close() throws Exception) ou java.io.Closeable (que estende AutoCloseable, com close() throws IOException).

    Se o corpo e o close() lançarem exceção, a do corpo prevalece e a do close() fica como suppressed (getSuppressed()).

    */
}
