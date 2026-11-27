
public class MergeSort implements SortingAlgorithm {

    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {

        comparisons = 0;
        swaps = 0;

        long start = System.nanoTime();

        if (array.length > 1) {
            mergeSort(array, 0, array.length - 1);
        }

        executionTime = System.nanoTime() - start;
    }

    private void mergeSort(int[] array, int left, int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSort(array, left, middle);
            mergeSort(array, middle + 1, right);

            merge(array, left, middle, right);
        }
    }

    private void merge(int[] array, int left,
                       int middle, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = middle + 1;
        int k = 0;

        while (i <= middle && j <= right) {

            comparisons++;

            if (array[i] <= array[j]) {
                temp[k++] = array[i++];
            } else {
                temp[k++] = array[j++];
            }

            swaps++;
        }

        while (i <= middle) {
            temp[k++] = array[i++];
            swaps++;
        }

        while (j <= right) {
            temp[k++] = array[j++];
            swaps++;
        }

        for (int x = 0; x < temp.length; x++) {
            array[left + x] = temp[x];
            swaps++;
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
