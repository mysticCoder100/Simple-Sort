public class Main {
    public static void main(String[] args) {
//        bubbleSortApp();
//        selectionSortApp();
        insertionSortApp();
//        personArrayApp();
    }

    private static void bubbleSortApp() {
        BubbleSort bs = new BubbleSort(10);

        bs.insert(64);
        bs.insert(34);
        bs.insert(25);
        bs.insert(12);
        bs.insert(22);
        bs.insert(11);
        bs.insert(90);

        bs.display();

//        bs.sort();
        bs.oddEvenSort();
        bs.display();
    }

    private static void selectionSortApp() {
        SelectionSort ss = new SelectionSort(10);

        ss.insert(64);
        ss.insert(34);
        ss.insert(25);
        ss.insert(12);
        ss.insert(22);
        ss.insert(11);
        ss.insert(90);

        ss.display();

        ss.sort();

        ss.display();
    }

    private static void insertionSortApp() {
        InsertionSort is = new InsertionSort(10);

        is.insert(11);
        is.insert(12);
        is.insert(15);
        is.insert(18);
        is.insert(22);
        is.insert(25);
        is.insert(34);
        is.insert(64);
        is.insert(90);

        is.display();

        is.sort();

        is.display();
    }

    private static void personArrayApp() {
        PersonArray pa = new PersonArray(10);

        pa.insert("Evans", "Patty", 24);
        pa.insert("Smith", "Doc", 59);
        pa.insert("Smith", "Lorraine", 37);
        pa.insert("Smith", "Paul", 37);
        pa.insert("Yee", "Tom", 43);
        pa.insert("Hashimoto", "Sato", 21);
        pa.insert("Stimson", "Henry", 29);
        pa.insert("Velasquez", "Jose", 72);
        pa.insert("Vang", "Minh", 22);
        pa.insert("Creswell", "Lucinda", 18);

        pa.display();

        pa.sort();
        System.out.println();

        pa.display();
    }

}