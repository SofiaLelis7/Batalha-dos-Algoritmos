
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numeros = {8, 3, 5, 1, 9, 2, 7};

        BubbleSort algoritmo = new BubbleSort();

        System.out.println("=== BATALHA DOS ALGORITMOS ===");
        System.out.println("Algoritmo: Bubble Sort");
        System.out.println("Vetor original: " + Arrays.toString(numeros));

        algoritmo.sort(numeros);

        System.out.println("Vetor ordenado: " + Arrays.toString(numeros));
        System.out.println("Comparações: " + algoritmo.getComparisons());
        System.out.println("Trocas: " + algoritmo.getSwaps());
        System.out.println("Tempo de execução: " + algoritmo.getExecutionTime() + " ns");
        System.out.println("Está ordenado? " + algoritmo.isSorted(numeros));
    }
}
