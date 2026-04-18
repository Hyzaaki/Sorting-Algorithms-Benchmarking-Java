package ordenacao;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Scanner;


public class AlgoritmosOrdenacao{

    //Função que retornará o tempo médio das 5 vezes que foram medidas da ordenação crescente:
    public static double tempoMedioCres (double [] tempoCres)
    {
        double aux;
        for (int m = 0; m < tempoCres.length; m++)
        {
            for (int n = 0; n < tempoCres.length - 1; n++)
            {
                if (tempoCres[n] > tempoCres[n+1])
                {
                    aux = tempoCres[n];
                    tempoCres[n] = tempoCres[n+1];
                    tempoCres[n+1] = aux;
                }
            }
        }
        return ((tempoCres[1] + tempoCres[2] + tempoCres[3])/3);
    }

    //Função que retornará o tempo médio das 5 vezes que foram medida da ordenação decrescente:
    public static double tempoMedioDecr (double [] tempoDecr)
    {
        double aux;
        for (int m = 0; m < tempoDecr.length; m++)
        {
            for (int n = 0; n < tempoDecr.length - 1; n++)
            {
                if (tempoDecr[n] > tempoDecr[n+1])
                {
                    aux = tempoDecr[n];
                    tempoDecr[n] = tempoDecr[n+1];
                    tempoDecr[n+1] = aux;
                }
            }
        }
        return ((tempoDecr[1] + tempoDecr[2] + tempoDecr[3])/3);
    }

    //Procedimento que ordena de modo crescente utilizando o método Insert:
    public static void insertSortCres(int vetor[])
    {
        int i, j, aux;
        for (i = 1; i < vetor.length; i++)
        {
            j = i;
            while (j > 0 && vetor[j - 1] > vetor[j])
            {
                aux = vetor[j];
                vetor[j] = vetor[j - 1];
                vetor[j - 1] = aux;
                j--;
            }
        }
    }

    //Procedimento que ordena de modo decrescente utilizando o método Insert:
    public static void insertSortDecr(int vetor[])
    {
        int j, aux;
        for (int i = 1; i < vetor.length; i++)
        {
            j = i;
            while (j > 0 && vetor[j - 1] < vetor[j])
            {
                aux = vetor[j];
                vetor[j] = vetor[j - 1];
                vetor[j - 1] = aux;
                j--;
            }
        }
    }


    //Procedimento que ordena de modo crescente utilizando o método Select:
    public static void selectSortCres (int vetor[])
    {
        int aux;
        for (int i = 0; i < vetor.length; i++)
        {
            int menor = i;
            for (int j = i + 1; j < vetor.length; j++)
            {
                if (vetor[j] < vetor[menor])
                    menor = j;
            }
            if (menor != i)
            {
                aux = vetor[i];
                vetor[i] = vetor[menor];
                vetor[menor] = aux;
            }
        }
    }

    //Procedimento que ordena de modo decrescente utilizando o método Select:
    public static void selectSortDecr (int vetor[])
    {
        int aux;
        for (int i = 0; i < vetor.length; i++)
        {
            int menor = i;
            for (int j = i + 1; j < vetor.length; j++)
            {
                if (vetor[j] > vetor[menor])
                    menor = j;
            }
            if (menor != i)
            {
                aux = vetor[i];
                vetor[i] = vetor[menor];
                vetor[menor] = aux;
            }
        }
    }


    //Procedimento que ordena de modo crescente utilizando o método Bubble:
    public static void bubbleSortCres (int vetor[])
    {
        int aux;
        for (int i = 0; i < vetor.length; i++)
        {
            for (int j = 0; j < vetor.length - 1; j++)
            {
                if (vetor[j] > vetor[j+1])
                {
                    aux = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = aux;
                }
            }
        }
    }

    //Procedimento que ordena de modo decrescente utilizando o método Bubble:
    public static void bubbleSortDecr (int vetor [])
    {
        int aux;
        for(int i = 0; i < vetor.length; i++)
        {
            for (int j = 0; j < vetor.length - 1 ; j++)
            {
                if(vetor[j] < vetor[j + 1])
                {
                    aux = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = aux;
                }
            }
        }
    }

    //Procedimento que ordena de modo crescente utilizando o método Merge:
    public static void mergeSortCres(int[] vetor, int[] vetorAux, int inicio, int fim)
    {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSortCres(vetor, vetorAux, inicio, meio);
            mergeSortCres(vetor, vetorAux, meio + 1, fim);
            intercalarCres(vetor, vetorAux, inicio, meio, fim);
        }
    }
    public static void intercalarCres(int vetor[], int vetorAux[], int inicio, int meio, int fim)
    {
        for (int k = inicio; k <= fim; k++)
            vetorAux[k] = vetor[k];

        int i = inicio;
        int j = meio + 1;
        for (int k = inicio; k <= fim; k++)
        {
            if (i > meio)
                vetor[k] = vetorAux[j++];

            else if (j > fim)
                vetor[k] = vetorAux[i++];

            else if (vetorAux[i] < vetorAux[j])
                vetor[k] = vetorAux[i++];
            else
                vetor[k] = vetorAux[j++];
        }
    }


    //Procedimento que ordena de modo decrescente utilizando o método Merge:
    public static void mergeSortDecr(int vetor[], int vetorAux[], int inicio, int fim)
    {
        if (inicio < fim)
        {
            int meio = (inicio + fim) / 2;
            mergeSortDecr(vetor, vetorAux, inicio, meio);
            mergeSortDecr(vetor, vetorAux, meio + 1, fim);
            intercalarDecr(vetor, vetorAux, inicio, meio, fim);
        }
    }
    private static void intercalarDecr(int vetor[], int vetorAux[], int inicio, int meio, int fim)
    {
        for (int k = inicio; k <= fim; k++)
            vetorAux[k] = vetor[k];

        int i = inicio;
        int j = meio + 1;
        for (int k = inicio; k <= fim; k++)
        {
            if (i > meio)
                vetor[k] = vetorAux[j++];

            else if (j > fim)
                vetor[k] = vetorAux[i++];

            else if (vetorAux[i] > vetorAux[j])
                vetor[k] = vetorAux[i++];

            else if (vetorAux[i] > vetorAux[j])
                vetor[k] = vetorAux[i++];

            else
                vetor[k] = vetorAux[j++];
        }
    }

    //Procedimento que ordena de modo crescente utilizando o método Heap:
    public static void heapSortCres(int vetor[])
    {
        //Montagem da arvore:
        arvoreHeapCres(vetor);
        int n = vetor.length;
        //Para uma arvore de tamnho n, ordene n-1 vezes:
        for (int i = vetor.length - 1; i > 0; i--)
        {
            int aux = vetor[i];
            vetor[i] = vetor[0];
            vetor[0] = aux;
            arvoreSortCres(vetor, 0, --n);
        }
    }
    public static void arvoreHeapCres(int vetor[])
    {
        for (int posicao = (vetor.length - 1) / 2; posicao > -1; posicao--)
            arvoreSortCres(vetor, posicao, vetor.length);
    }
    public static void arvoreSortCres(int vetor[], int posicao, int n)
    {
        int filhoUm = (2 * posicao) + 1;
        int filhoDois = filhoUm + 1;
        if (filhoUm < n)
        {
            if (filhoDois < n)
            {
                //Se ainda estiver dentro do vetor, testa qual é o maior filho:
                if (vetor[filhoUm] < vetor[filhoDois])
                    filhoUm = filhoDois;
            }
            if (vetor[filhoUm] > vetor[posicao])
            {
                int aux = vetor[filhoUm];
                vetor[filhoUm] = vetor[posicao];
                vetor[posicao] = aux;
                //Remontagem da árvore:
                arvoreSortCres(vetor, filhoUm, n);
            }
        }
    }


    //Procedimento que ordena de modo decrescente utilizando o método Heap:
    public static void heapSortDecr(int vetor[])
    {
        //Montagem da arvore:
        arvoreHeapDecr(vetor);
        int n = vetor.length;
        //Para uma arvore de tamnho n, ordene n-1 vezes:
        for (int i = vetor.length - 1; i > 0; i--)
        {
            int aux = vetor[i];
            vetor[i] = vetor[0];
            vetor[0] = aux;
            arvoreSortDecr(vetor, 0, --n);
        }
    }
    public static void arvoreHeapDecr(int vetor[])
    {
        for (int posicao = (vetor.length - 1) / 2; posicao > -1; posicao--)
            arvoreSortDecr(vetor, posicao, vetor.length);
    }
    public static void arvoreSortDecr(int vetor[], int posicao, int tamanho)
    {
        int filhoUm = 2 * posicao + 1;
        int filhoDois = filhoUm + 1;
        if (filhoUm < tamanho)
        {
            if (filhoDois < tamanho)
            {
                //Se ainda estiver dentro do vetor, testa qual é o maior filho:
                if (vetor[filhoUm] > vetor[filhoDois])
                    filhoUm = filhoDois;
            }
            if (vetor[filhoUm] < vetor[posicao])
            {
                int aux = vetor[filhoUm];
                vetor[filhoUm] = vetor[posicao];
                vetor[posicao] = aux;
                //Remontagem da árvore:
                arvoreSortDecr(vetor, filhoUm, tamanho);
            }
        }
    }



    //Procedimento que ordena de modo decrescente utilizando o método Quick:
    public static void quickSortCres (int vetor[], int i, int j)
    {
        if (i < j)
        {
            int posPivo = trocaCres(vetor, i, j);
            quickSortCres(vetor, i, posPivo - 1);
            quickSortCres(vetor, posPivo + 1, j);
        }
    }
    public static int trocaCres (int vetor[], int i, int j)
    {
        int pivo = vetor[i];
        int inicio = i + 1, fim = j;
        while (inicio <= fim)
        {
            if (vetor[inicio] <= pivo) inicio++;
            else if (pivo < vetor[fim]) fim--;
            else if (inicio <= fim)
            {
                int aux;
                aux = vetor[inicio];
                vetor[inicio] = vetor[fim];
                vetor[fim] = aux;
                inicio++;
                fim--;
            }
        }
        vetor[i] = vetor[fim];
        vetor[fim] = pivo;
        return fim;
    }


    //Procedimento que ordena de modo decrescente utilizando o método Quick:
    public static void quickSortDecr (int vetor[], int o, int p)
    {
        if (o < p)
        {
            int posPivo = trocaDecr(vetor, o, p);
            quickSortDecr(vetor, o, posPivo - 1);
            quickSortDecr(vetor, posPivo + 1, p);
        }
    }
    public static int trocaDecr (int vetor[], int o, int p)
    {
        int pivo = vetor[o];
        int inicio = o + 1, fim = p;
        while (inicio <= fim)
        {
            if (vetor[inicio] >= pivo) inicio++;
            else if (pivo > vetor[fim]) fim--;
            else if (inicio <= fim)
            {
                int aux;
                aux = vetor[fim];
                vetor[fim] = vetor[inicio];
                vetor[inicio] = aux;
                inicio++;
                fim--;
            }
        }
        vetor[o] = vetor[fim];
        vetor[fim] = pivo;
        return fim;
    }



    public static void main(String[] args)
    {
        //É preciso tratar o método pois ele lança excecão. Se o caminho esteja errado, o método vai dar erro.
        try
        {
            Scanner scan = new Scanner (System.in);

            File arquivo = new File("dataset.txt");
            //Abrindo o arquivo que contém as informações necessárias;

            FileReader leitor = new FileReader(arquivo);
            //"Método" que permite a leitura;

            BufferedReader br = new BufferedReader(leitor);
            //É preciso ler linha por linha, e o buffered fornece o read line até encontrar um \n, ou seja, enter;

            int tam;
            System.out.println("Informe a quantidade de registros que deseja organizar: \n");
            tam = scan.nextInt();

            String linha = " ";
            int [] vetorC = new int [tam];
            //Vetor que contém as informações de 'room_id' para ordenar de modo crescente;

            int [] vetorD = new int [tam];
            //Vetor que contém as informações de 'room_id' para ordenar de modo decrescente;

            int [] vetorO = new int[tam];

            int i = 0;
			/*
			 	Contador para parar a leitura quando chegar em uma determinada linha (pois como o
				vetor tem um certo tamanho, não preciso guardar nem ler o resto;
			*/

            String sep = "\t";
            //String que irá separar as informações de cada linha;
            String [] pedacos;
            //Separa a linha em pedaços;

            linha = br.readLine();

            //Enquanto a quantidade de linha lida for menor a que foi pedida, continue:
            while (i < tam)
            {
                //Se a linha não contém 'room_id', ou seja, se não for a primeira linha do arquivo, faça:
                if (!linha.contains("room_id"))
                {
                    pedacos = linha.split(sep);
                    int valor = Integer.parseInt(pedacos[0]);

                    vetorC[i] = valor;
                    vetorD[i] = valor;
                    vetorO[i] = vetorC[i];
                    i++;
                }
                linha = br.readLine();
            }

            leitor.close();
            br.close();

            long tempoInicialCres;
            long tempoFinalCres;

            long tempoInicialDecr;
            long tempoFinalDecr;
            //Contadores de tempo;

            double mediaTempoCres;
            double mediaTempoDecr;

            double [] tempoCres = new double [5];
            double [] tempoDecr = new double [5];
            //vetor que guarda os 5 tempos medidos;

            DecimalFormat df = new DecimalFormat("###,##0.00");
            //Indica quantas casas depois da vírgula serão mostradas;

            int op = -1;
            //Enquanto a opção digitada não for 'Sair', continue:
            while (op != 0)
            {
                System.out.println("\nInforme qual método de ordenação deseja realizar? ");
                System.out.print("1 - Insert Sort;\n2 - Select Sort;\n3 - Bubble Sort;\n4 - Merge Sort;\n5 - Heap Sort;\n6 - Quick Sort;\n0 - Sair.\n");
                op = scan.nextInt();

                if (op == 1)
                {
                    //Ordenando o vetor de modo aleatório:
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        insertSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        tempoInicialDecr = System.nanoTime();
                        insertSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;

                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em INSERT SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em INSERT SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        tempoInicialCres = System.nanoTime();
                        insertSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);
                        //Dividido por 10^-3, assim o tempo estará sendo contado em microssegundos;

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        tempoInicialDecr = System.nanoTime();
                        insertSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em INSERT SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em INSERT SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {

                        tempoInicialDecr = System.nanoTime();
                        insertSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];


                        tempoInicialCres = System.nanoTime();
                        insertSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }


                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em INSERT SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em INSERT SORT é de "+df.format(mediaTempoCres)+" ns.");

                }



                else if (op == 2)
                {
                    //Ordenando o vetor de modo aleatório:
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        selectSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        tempoInicialDecr = System.nanoTime();
                        selectSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em SELECT SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em SELECT SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        tempoInicialCres = System.nanoTime();
                        selectSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        tempoInicialDecr = System.nanoTime();
                        selectSortDecr(vetorC);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em SELECT SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em SELECT SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {

                        tempoInicialDecr = System.nanoTime();
                        selectSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];

                        tempoInicialCres = System.nanoTime();
                        selectSortCres(vetorD);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }


                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em SELECT SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em SELECT SORT é de "+df.format(mediaTempoCres)+" ns.");
                }

                else if (op == 3)
                {
                    //Ordenando o vetor de modo aleatório:
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        bubbleSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        tempoInicialDecr = System.currentTimeMillis();
                        bubbleSortDecr(vetorD);
                        tempoFinalDecr = (System.currentTimeMillis() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        tempoInicialCres = System.nanoTime();
                        bubbleSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        tempoInicialDecr = System.nanoTime();
                        bubbleSortDecr(vetorC);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {

                        tempoInicialDecr = System.nanoTime();
                        bubbleSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];

                        tempoInicialCres = System.nanoTime();
                        bubbleSortCres(vetorD);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }


                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em BUBBLE SORT é de "+df.format(mediaTempoCres)+" ns.");
                }

                else if (op == 4)
                {
                    //Ordenando o vetor de modo aleatório:
                    int auxiliar [] = new int[vetorO.length];

                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        mergeSortCres(vetorC, auxiliar, 0, vetorO.length - 1);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        tempoInicialDecr = System.nanoTime();
                        mergeSortDecr(vetorD, auxiliar, 0, vetorO.length - 1);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em MERGE SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em MERGE SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        tempoInicialCres = System.nanoTime();
                        mergeSortCres(vetorC, auxiliar, 0, vetorO.length - 1);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        tempoInicialDecr = System.nanoTime();
                        mergeSortDecr(vetorC, auxiliar, 0, vetorO.length - 1);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em MERGE SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em MERGE SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {

                        tempoInicialDecr = System.nanoTime();
                        mergeSortDecr(vetorD, auxiliar, 0, vetorO.length - 1);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];

                        tempoInicialCres = System.nanoTime();
                        mergeSortCres(vetorD, auxiliar, 0, vetorO.length - 1);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }


                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em MERGE SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em MERGE SORT é de "+df.format(mediaTempoCres)+" ns.");
                }

                else if (op == 5)
                {
                    //Ordenando o vetor de modo aleatório:
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        heapSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        tempoInicialDecr = System.nanoTime();
                        heapSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em HEAP SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em HEAP SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        tempoInicialCres = System.nanoTime();
                        heapSortCres(vetorC);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        tempoInicialDecr = System.nanoTime();
                        heapSortDecr(vetorC);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em HEAP SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em HEAP SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {

                        tempoInicialDecr = System.nanoTime();
                        heapSortDecr(vetorD);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];

                        tempoInicialCres = System.nanoTime();
                        heapSortCres(vetorD);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em HEAP SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em HEAP SORT é de "+df.format(mediaTempoCres)+" ns.");
                }

                else if (op == 6)
                {

                    //Ordenando o vetor de modo aleatório:
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        int i1 = 0, j = vetorO.length - 1;

                        for (int t = 0; t < vetorO.length; t++)
                        {
                            vetorC[t] = vetorO[t];
                            vetorD[t] = vetorO[t];
                        }

                        tempoInicialCres = System.nanoTime();
                        quickSortCres(vetorC, i1, j);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        i1 = 0;
                        j = vetorO.length - 1;

                        tempoInicialDecr = System.nanoTime();
                        quickSortDecr(vetorD, i1, j);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    System.out.println("\n\nVetor desordenado: ");
                    System.out.println(Arrays.toString(vetorO));

                    System.out.println("\n\nVetor ordenado de modo crescente: ");
                    System.out.println(Arrays.toString(vetorC));

                    System.out.println("\n\nVetor ordenado de modo decrescente: ");
                    System.out.println(Arrays.toString(vetorD));



                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio ordenado de modo CRESCENTE em QUICK SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio ordenado de modo DECRESCENTE em QUICK SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo CRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        int i1 = 0, j = vetorO.length - 1;

                        tempoInicialCres = System.nanoTime();
                        quickSortCres(vetorC, i1, j);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorD[t] = vetorC[t];

                        i1 = 0;
                        j = vetorO.length - 1;

                        tempoInicialDecr = System.nanoTime();
                        quickSortDecr(vetorC, i1, j);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;
                    }

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para CRESCENTE em QUICK SORT é de "+df.format(mediaTempoCres)+" ns.");

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo CRESCENTE para DECRESCENTE em QUICK SORT é de "+df.format(mediaTempoDecr)+" ns.");



                    //Ordenando com o vetor já ordenado de modo DECRESCENTE;
                    for (int m = 0; m < tempoCres.length; m++)
                    {
                        int i1 = 0, j = vetorO.length - 1;

                        tempoInicialDecr = System.nanoTime();
                        quickSortDecr(vetorD, i1, j);
                        tempoFinalDecr = (System.nanoTime() - tempoInicialDecr);

                        tempoDecr[m] = (int) tempoFinalDecr;


                        for (int t = 0; t < vetorO.length; t++)
                            vetorC[t] = vetorD[t];

                        i1 = 0;
                        j = vetorO.length - 1;

                        tempoInicialCres = System.nanoTime();
                        quickSortCres(vetorD, i1, j);
                        tempoFinalCres = (System.nanoTime() - tempoInicialCres);

                        tempoCres[m] = (int) tempoFinalCres;
                    }

                    mediaTempoDecr = tempoMedioDecr(tempoDecr);
                    //Chama a função que retorna a média descrescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para DECRESCENTE em QUICK SORT é de "+df.format(mediaTempoDecr)+" ns.");

                    mediaTempoCres = tempoMedioCres(tempoCres);
                    //Chama a função que retorna a média crescente;
                    System.out.println("\nO tempo médio do vetor já ordenado de modo DECRESCENTE para CRESCENTE em QUICK SORT é de "+df.format(mediaTempoCres)+" ns.");
                }

                //Se a opção digitada for um número negativo ou maior que 6 (nenhuma das opções existentes), faça:
                else if (op < 0 || op > 6)
                {
                    System.out.println("\nOpção inválida, digite novamente: ");
                    op = scan.nextInt();
                }

                else if (op == -1)
                    System.exit(0);
            }

            scan.close();


        } catch( IOException erro)
        {
            System.out.println("\nErro.");
        }
    }
}
