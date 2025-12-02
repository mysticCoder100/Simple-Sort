public class SelectionSort extends Sorting {

    public SelectionSort(int max) {
        super(max);
    }

    public void sort() {
        int currentIndex, scanIndex, smallestIndex;

        for (currentIndex = 0; currentIndex < nElems - 1; currentIndex++) {
            smallestIndex = currentIndex;

            for (scanIndex = currentIndex + 1; scanIndex < nElems; scanIndex++) {
                if (a[scanIndex] < a[smallestIndex]) {
                    smallestIndex = scanIndex;
                }
            }

            swap(smallestIndex, currentIndex);
        }
    }

}
