public class BubbleSort extends Sorting {

    public BubbleSort(int max) {
        super(max);
    }

    public void sort() {
        int left = 0;
        int right = nElems - 1;

        while (left < right) {
            int in = left;

            while (in < right) {
                if (a[in] > a[in + 1]) {
                    swap(in, in + 1);
                }
                in++;
            }
            right--;

            in = right;

            while (in > left) {
                if (a[in] < a[in - 1]) {
                    swap(in, in - 1);
                }
                in--;
            }
            left++;
        }
    }

    public void oddEvenSort() {
        boolean swapped = true;

        while (swapped) {
            swapped = false;

            for (int i = 1; i < nElems - 1; i += 2) {
                if (a[i] > a[i + 1]) {
                    swap(i, i + 1);
                    swapped = true;
                }
            }

            for (int j = 0; j < nElems - 1; j += 2) {
                if (a[j] > a[j + 1]) {
                    swap(j, j + 1);
                    swapped = true;
                }
            }

        }
    }
}
