public class Topdown {
    private int[] array;
    private int currentsize;
    public long counter = 0;
    public Topdown(int capacity) {
        array = new int[capacity + 1];
    }

    public void insert(int x) {
        if (currentsize == array.length - 1) {
            int[] aarray = new int[array.length * 2];
            for (int i = 0; i < array.length; ++i) {
                aarray[i] = array[i];
            }
            array = aarray;
        }
        int hole = ++currentsize;
        array[0] = x;
        ++counter;
        while (x > array[hole / 2]) {
            ++counter;
            array[hole] = array[hole / 2];
            ++counter;
            hole /= 2;
        }
        ++counter;
        array[hole] = x;
        ++counter;

    }
    public void heapsort() {
        for (int j = currentsize; j > 1; --j) {
            int temp = array[1];
            array[1] = array[j];
            array[j] = temp;
            counter+=2;
            percdown(1, j - 1);
        }
    }
    public static int leftchild(int i ) {
        return i*2;
    }
    public void percdown(int i, int n) {
        int child;
        int temp;
        for(temp = array[i] ; leftchild(i) <= n ; i = child) {
            child = leftchild(i);
            if (child != n) {
                ++counter;
                if (array[child] < array[child + 1]) {
                    ++child;
                }
            }
            ++counter;
            if (array[child] > temp) {
                array[i] = array[child];
                ++counter;
            } else {
                break;
            }
        }
        array[i] = temp;
        ++counter;
    }
}


