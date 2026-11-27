
import java.util.Arrays;
import java.util.Random;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Benchmark {

    private static final int[] TAMANHOS = {
            100, 1000, 5000, 10000, 50000, 100000
    };

    private static final int EXECUCOES = 5;
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       BATALHA DOS ALGORITMOS");
        System.out.println("======================================");

        File arquivo = new File("resultados.csv");

        try (PrintWriter csv = new PrintWriter(
                new FileWriter(arquivo))) {

            csv.println("Tamanho;Tipo;Algoritmo;Tempo_Medio_ns;Comparacoes_Medias;Movimentacoes_Medias;Status");

            for (int tamanho : TAMANHOS) {

                System.out.println("\nTamanho do vetor: " + tamanho);

                executarTestes(tamanho, "Aleatório", csv);
                executarTestes(tamanho, "Ordenado", csv);
                executarTestes(tamanho, "Invertido", csv);
            }

            System.out.println("\n======================================");
            System.out.println("Benchmark finalizado!");
            System.out.println("Arquivo resultados.csv criado!");
            System.out.println("======================================");

        } catch (IOException e) {

            System.out.println("Erro ao criar o arquivo CSV: "
                    + e.getMessage());
        }

        System.out.println("\nCAMINHO COMPLETO DO ARQUIVO:");
        System.out.println(arquivo.getAbsolutePath());

        System.out.println("\nArquivo existe? " + arquivo.exists());
    }

    private static void executarTestes(
            int tamanho, String tipo, PrintWriter csv) {

        System.out.println("\nTipo de vetor: " + tipo);

        int[] original = gerarVetor(tamanho, tipo);

        SortingAlgorithm[] algoritmos = {
                new BubbleSort(),
                new InsertionSort(),
                new SelectionSort(),
                new MergeSort(),
                new QuickSort()
        };

        for (SortingAlgorithm algoritmo : algoritmos) {

            String nome = algoritmo.getClass().getSimpleName();

            if (tamanho > 50000 &&
                    (algoritmo instanceof BubbleSort ||
                            algoritmo instanceof InsertionSort ||
                            algoritmo instanceof SelectionSort)) {

                System.out.println(
                        nome + ": Não executado (limite de tamanho)"
                );

                csv.println(
                        tamanho + ";" + tipo + ";" + nome +
                                ";;;;Não executado"
                );

                continue;
            }

            long totalTempo = 0;
            long totalComparacoes = 0;
            long totalMovimentos = 0;

            for (int i = 0; i < EXECUCOES; i++) {

                int[] copia = Arrays.copyOf(
                        original, original.length
                );

                algoritmo.sort(copia);

                if (!algoritmo.isSorted(copia)) {

                    throw new IllegalStateException(
                            nome + " produziu um vetor incorretamente ordenado!"
                    );
                }

                // Descarta a primeira execução (aquecimento).
                if (i > 0) {

                    totalTempo += algoritmo.getExecutionTime();
                    totalComparacoes += algoritmo.getComparisons();
                    totalMovimentos += algoritmo.getSwaps();
                }
            }

            long mediaTempo = totalTempo / 4;
            long mediaComparacoes = totalComparacoes / 4;
            long mediaMovimentos = totalMovimentos / 4;

            System.out.println(
                    nome +
                            " | Tempo médio: " + mediaTempo + " ns" +
                            " | Comparações médias: " + mediaComparacoes +
                            " | Movimentações médias: " + mediaMovimentos
            );

            csv.println(
                    tamanho + ";" + tipo + ";" + nome + ";" +
                            mediaTempo + ";" + mediaComparacoes + ";" +
                            mediaMovimentos + ";Executado"
            );
        }
    }

    private static int[] gerarVetor(int tamanho, String tipo) {

        int[] vetor = new int[tamanho];

        switch (tipo) {

            case "Aleatório":

                for (int i = 0; i < tamanho; i++) {
                    vetor[i] = RANDOM.nextInt(100000);
                }

                break;

            case "Ordenado":

                for (int i = 0; i < tamanho; i++) {
                    vetor[i] = i;
                }

                break;

            case "Invertido":

                for (int i = 0; i < tamanho; i++) {
                    vetor[i] = tamanho - i;
                }

                break;
        }

        return vetor;
    }
}
