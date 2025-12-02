public abstract class Sorting  {
    protected long[] a;
    protected int nElems;

    public Sorting(int max){
        nElems = 0;
        a = new long[max];
    }

    public void insert(long newItem){
        a[nElems++] = newItem;
    }

    abstract void sort();

    public void display() {
        System.out.print("{ ");
        for (int j = 0; j < nElems; j++) {
            System.out.print(a[j]);
            if (j < nElems - 1) System.out.print(", ");
        }
        System.out.println(" }");
    }

    protected void swap(int first, int second) {
        long temp = a[first];
        a[first] = a[second];
        a[second] = temp;
    }

    public float median() {
        int middleValueIndex = 0 + ((nElems - 0)/2);
        if (nElems % 2 == 1) {
            return a[middleValueIndex];
        } else {
            return (float) (a[middleValueIndex] + a[middleValueIndex - 1])/2;
        }
    }

    public long[] noDups() {
        int uniqueCount = 1;
        this.sort();
        for(int i = 1; i < nElems; i++) {
            if (a[i] != a[uniqueCount-1]) {
                a[uniqueCount++] = a[i];
            }
        }

        long[] newArray = new long[uniqueCount];
        newArray[0] = a[0];
        int count = 0;
        for (int i = 1; i < uniqueCount; i++) {
            if (a[i] != a[i-1]) {
                newArray[++count] = a[i];
            }
        }

        return newArray;
    }
}
