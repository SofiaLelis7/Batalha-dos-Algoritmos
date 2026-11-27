
public class QuickSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;

        long start = System.nanoTime();

        if (array.length > 1) {
            quickSort(array, 0, array.length - 1);
        }

        executionTime = System.nanoTime() - start;
    }

    private void quickSort(int[] array, int low, int high) {
        while (low < high) {
            int i = low;
            int j = high;

            int pivot = array[low + (high - low) / 2];

            while (i <= j) {
                while (i <= high) {
                    comparisons++;
                    if (array[i] < pivot) {
                        i++;
                    } else {
                        break;
                    }
                }

                while (j >= low) {
                    comparisons++;
                    if (array[j] > pivot) {
                        j--;
                    } else {
                        break;
                    }
                }

                if (i <= j) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;

                    swaps++;
                    i++;
                    j--;
                }
            }

            // Processa recursivamente a menor partição
            // e continua com a maior usando o while.
            if (j - low < high - i) {
                if (low < j) {
                    quickSort(array, low, j);
                }
                low = i;
            } else {
                if (i < high) {
                    quickSort(array, i, high);
                }
                high = j;
            }
        }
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
