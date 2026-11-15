/*
As três classes implementam a interface Set, portanto não permitem elementos duplicados.

Entretanto, possuem diferenças importantes:

Característica	      HashSet	                   LinkedHashSet	                  TreeSet
Ordem	              Não garante ordem	           Ordem de inserção	              Ordem crescente
Busca	              O(1) médio	               O(1) médio	                      O(log n)
Inserção	          O(1) médio	               O(1) médio	                      O(log n)
Remoção	              O(1) médio	               O(1) médio	                      O(log n)
Memória	              Geralmente menor	           Maior que HashSet	              Estrutura de árvore


Os custos apresentados são complexidades médias para as operações de HashSet e LinkedHashSet
e custos assintóticos para TreeSet.

HashSet

Não mantém uma ordem específica dos elementos. É indicado quando precisamos armazenar elementos únicos
e realizar operações rapidamente.

LinkedHashSet

Mantém a ordem em que os elementos foram inseridos. É indicado quando precisamos evitar duplicações sem perder
a ordem de inserção.

TreeSet

Organiza os elementos automaticamente em ordem crescente (ou conforme um comparador definido).
É indicado quando precisamos manter os dados ordenados.
 */