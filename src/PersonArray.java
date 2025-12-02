public class PersonArray  {
    private final Person[] a;
    int nElems;

    public PersonArray(int max) {
        nElems = 0;
        a = new Person[max];
    }

    public void insert(String firstname, String lastname, int age) {
        a[nElems++] = new Person(firstname, lastname, age);
    }

    public void display() {
        for (int i = 0; i < nElems; i++) {
            a[i].displayPerson();
        }
    }

    public void sort() {
        for (int out = 0; out < nElems; out++) {
            Person temp = a[out];
            int in = out;

            while( in > 0 && a[in - 1].getLastname().compareTo(temp.getLastname()) > 0  ) {
                a[in] = a[in -1];
                in--;
            }

            a[in] = temp;
        }
    }
}
