public class InsertionSort extends Sorting {
    public InsertionSort(int max) {
        super(max);
    }

    public void sort() {
        int position, currentIndex, copies = 0, comparisons = 0;

        for (currentIndex = 1; currentIndex < nElems; currentIndex++) {
            long cardInHand = a[currentIndex];
            position = currentIndex;

            while (position > 0) {
                ++comparisons;
                if (a[position - 1] >= cardInHand) {
                    a[position] = a[position - 1];
                    ++copies;
                    position--;
                } else {
                    break;
                }
            }

            a[position] = cardInHand;
        }
        
        System.out.println(copies + comparisons);
    }
}
