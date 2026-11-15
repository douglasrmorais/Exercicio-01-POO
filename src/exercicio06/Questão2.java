
   /*

    As três estruturas possuem comportamentos diferentes.



    Interface     	Características	                                               Exemplo de utilização
    List	      Permite elementos repetidos e mantém uma sequência ordenada.	   Lista de produtos de uma loja.
    Set           Não permite elementos duplicados.	                               Cadastro de e-mails únicos.
    Map	          Armazena dados em pares de chave e valor.	                       Cadastro de usuários por CPF.

            List
- Permite elementos repetidos.
- Mantém a ordem de inserção.
- Permite acessar elementos pelo índice.

    */



    //  Exemplo:

  /*  List<String> nomes = new ArrayList<>();

nomes.add("Douglas");
nomes.add("Maria");
nomes.add("Douglas");


   // Resultado:
    // [Douglas, Maria, Douglas]


   /*
   Set

- Não permite elementos duplicados.
            - Não possui acesso por índice.
- A ordenação depende da implementação utilizada.

*/


    //Exemplo:

  /*  Set<String> nomes = new HashSet<>();

nomes.add("Douglas");
nomes.add("Maria");
nomes.add("Douglas");


  //  Resultado: apenas dois nomes serão armazenados.


    /*


    Map
- Armazena informações no formato chave e valor.
- Cada chave deve ser única.
- Os valores podem se repetir.

     */



    //Exemplo:

  /*  Map<Integer, String> usuarios = new HashMap<>();

usuarios.put(1, "Douglas");
usuarios.put(2, "Maria");
usuarios.put(3, "João");

*/