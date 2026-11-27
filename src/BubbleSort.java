
public class BubbleSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;

        long start = System.nanoTime();

        for (int i = 0; i < array.length - 1; i++) {
            boolean trocou = false;

            for (int j = 0; j < array.length - 1 - i; j++) {
                comparisons++;

                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    swaps++;
                    trocou = true;
                }
            }

            if (!trocou) {
                break;
            }
        }

        executionTime = System.nanoTime() - start;
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public long getSwaps() {
        return swaps;
    }

    @Override
    public long getExecutionTime() {
        return executionTime;
    }

    @Override
    public boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1] > array[i]) {
                return false;
            }
        }

        return true;
    }
}
