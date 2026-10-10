package exercicio03;

public class Questão4 {

    /*
Em Java, todo array é um objeto e fica no heap. O que muda é o conteúdo de cada posição.

 a) Alocação de memória

int[] / double[]: new int[5] reserva um bloco contíguo com os 5 valores guardados diretamente nas posições,
todos inicializados com o padrão do tipo (0, 0.0, false).
Aluno[] / Produto[]: new Aluno[5] reserva só 5 referências (ponteiros), todas inicializadas com null.
Nenhum objeto Aluno existe ainda. Cada um precisa ser criado com new Aluno(...) e atribuído à posição.
Os objetos ficam espalhados no heap, e o array guarda apenas os endereços deles.

 b) Cuidados ao acessar um array de objetos

NullPointerException: chamar alunos[0].getNome() antes de criar o objeto lança essa exceção.
Inicialize as posições ou teste if (alunos[i] != null). Foi por isso que usei o contador qtdAlunos na Turma,
para percorrer só as posições preenchidas.
Cópia de referência: Aluno[] b = a; não copia os objetos, e os dois arrays apontam para os mesmos.
Mesmo com Arrays.copyOf a cópia é rasa, então alterar um objeto por um array afeta o outro.
ArrayIndexOutOfBoundsException: vale para qualquer array, então respeite o limite 0 a length - 1.
Comparação: == compara referências, não conteúdo. Para comparar objetos, use equals().
Tamanho fixo: o array não cresce. Se precisar de mais espaço, crie outro maior e copie, ou use ArrayList<Aluno>.


   */

}
