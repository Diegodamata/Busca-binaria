import java.util.Scanner;

public class BuscaBinaria{
    public static void main(String[] args){
        
        //Algoritmo de busca binaria

        //Logica: preciso ir dividindo o vetor ao meio, utilizando recursividade ate encontrar o elemento desejado

        //Para usar a busca binaria o vetor precisa estar ordenado, nessa implementação vou utilizar o algoritmo de ordenação Quick-sort
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o tamanho o vetor: ");
        int tamanho = sc.nextInt();

        int[] vetor = new int[tamanho];

        for(int i=0; i<tamanho; i++){
            System.out.print("Informe o valor: ");
            vetor[i] = sc.nextInt();
        }

        System.out.println();
        System.out.println("Vetor Desordenado:");
        for (int i : vetor) {
            System.out.print(" " + i);
        }

        quickSort(vetor, 0, tamanho-1);

        System.out.println();
        System.out.println("Vetor Ordenado com Quick-sort:");
        for (int i : vetor) {
            System.out.print(" " + i);
        }

        System.out.println();
        System.out.print("Informe o valor que deseja encontrar no vetor. \nSerá retornado a posição desse valor: ");
        int valorDesejado = sc.nextInt();

        int resultado = buscaBinaria(vetor, 0, tamanho-1, valorDesejado);

        if (resultado >= 0) {
            System.out.println("O valor " + valorDesejado + " está na posição: " + resultado + "!");
        }
        else{
            System.out.println("Valor: " + valorDesejado + " não encontrado!");
        }

        sc.close();
    }

    public static void quickSort(int[] vetor, int inicio, int fim){
        if (inicio < fim) {
            int posicao = posicaoElementoOrdenado(vetor, inicio, fim);
            quickSort(vetor, inicio, posicao-1);
            quickSort(vetor, posicao+1, fim);
        }
    }

    public static int posicaoElementoOrdenado(int[] vetor, int inicio, int fim){

        int pivo = (vetor[inicio] + vetor[fim]) / 2;

        while (inicio < fim) {
            
            while (inicio < fim && vetor[inicio] <= pivo) {
                inicio++;
            }

            while (inicio < fim && vetor[fim] > pivo) {
                fim--;
            }

            int aux = vetor[inicio];
            vetor[inicio] = vetor[fim];
            vetor[fim] = aux;

        }

        return inicio;
    }

    public static int buscaBinaria(int[] vetor, int inicio, int fim, int valorDesejado){
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;

            if(vetor[meio] == valorDesejado){
                return meio;
            }
            else if (vetor[meio] < valorDesejado) {
                return buscaBinaria(vetor, meio+1, fim, valorDesejado);
            }
            else{
                return buscaBinaria(vetor, inicio, meio-1, valorDesejado);
            }
        }
        else{
            return -1;
        }
    }
}