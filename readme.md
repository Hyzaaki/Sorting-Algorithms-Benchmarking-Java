# Análise de Performance: Algoritmos de Ordenação

## 📝 Sobre o Projeto
Este projeto implementa e analisa o desempenho de seis algoritmos clássicos de ordenação. O objetivo é validar a teoria da complexidade computacional através de testes experimentais, medindo o tempo de resposta em diferentes cenários de estresse de dados.

## ⚙️ Algoritmos Implementados
O sistema avalia métodos com diferentes ordens de complexidade:
* **Iterativos ($O(n^2)$):** Insertion Sort, Selection Sort e Bubble Sort.
* **Recursivos ($O(n \log n)$):** Merge Sort, Heap Sort e Quick Sort.

## 📊 Análise Experimental (Benchmarking)
As medições foram realizadas com volumes de dados entre **2.000 e 128.000 registros**, cobrindo os seis estados possíveis de entrada e saída:

### 1. Cenários Aleatórios
Compara a eficiência dos algoritmos quando os dados de entrada não possuem nenhuma ordenação prévia.
<p align="center">
  <img src="graficos/aleatoriocrescente.png" width="50%" />
  <img src="graficos/aleatoriodecrescente.png" width="48%" />
</p>

### 2. Cenários de Melhor Caso (Crescente)
Analisa o comportamento dos algoritmos quando os dados já estão parcialmente ou totalmente ordenados na ordem desejada.
<p align="center">
  <img src="graficos/crescentecrescente.png" width="48%" />
  <img src="graficos/crescentedecrescente.png" width="50%" />
</p>

### 3. Cenários de Pior Caso (Decrescente)
Avalia a performance quando a entrada está na ordem inversa, exigindo o número máximo de permutações.
<p align="center">
  <img src="graficos/decrescentecrescente.png" width="48%" />
  <img src="graficos/decrescentedecrescente.png" width="48%" />
</p>

### 4. Desempenho por Algoritmo Individual
Análise detalhada da curva de crescimento de tempo para cada método implementado:
<p align="center">
  <img src="graficos/bubblesort.png" width="48%" />
  <img src="graficos/insertsort.png" width="51%" />
</p>
<p align="center">
  <img src="graficos/selectsort.png" width="50%" />
  <img src="graficos/mergesort.png" width=48%" />
</p>
<p align="center">
  <img src="graficos/quicksort.png" width="50%" />
  <img src="graficos/heapsort.png" width="48%" />
</p>

## 🔬 Conclusões Técnicas
* **Estabilidade:** Métodos como Merge Sort e Insertion Sort mantêm a ordem de elementos iguais.
* **Escalabilidade:** Conforme o volume de dados cresce, a diferença entre algoritmos $O(n^2)$ e $O(n \log n)$ torna-se exponencial.

## 🛠️ Tecnologias
* **Linguagem:** Java.
* **Ferramenta de Medição:** `System.nanoTime()` (Alta precisão).