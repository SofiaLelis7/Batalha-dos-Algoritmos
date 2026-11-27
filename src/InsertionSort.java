
public class InsertionSort implements SortingAlgorithm {

    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {

        comparisons = 0;
        swaps = 0;

        long start = System.nanoTime();

        for (int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;

            while (j >= 0) {

                comparisons++;

                if (array[j] > key) {
                    array[j + 1] = array[j];
                    swaps++;
                    j--;
                } else {
                    break;
                }
            }

            array[j + 1] = key;
            swaps++;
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
