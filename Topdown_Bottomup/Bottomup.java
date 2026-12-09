public class Bottomup {
    private int[] array;
    private int currentsize;
    public long counter = 0;

    public Bottomup(int[] items) {
        array = new int[items.length + 1];
        for (int i = 0; i < items.length; i++) {
            array[i + 1] = items[i];
        }
        currentsize = items.length;
        buildHeap();
    }
    public void buildHeap() {
        for (int i = currentsize / 2; i > 0; --i) {
            percolatedown(i, currentsize);
        }
    }

    public void percolatedown(int hole, int n) {
        int child;
        int tmp = array[hole];
        while (hole * 2 <= n) {
            child = hole * 2;
            if (child != n) {
                ++counter;
                if (array[child + 1] > array[child]) {
                    ++child;
                }
            }
            ++counter;
            if (array[child] > tmp) {
                array[hole] = array[child];
                ++counter;
                hole = child;
            } else {
                break;
            }
        }
        array[hole] = tmp;
        ++counter;
    }

    public void heapsort() {
        for (int j = currentsize; j > 1; --j) {
            int temp = array[1];
            array[1] = array[j];
            array[j] = temp;
            counter +=2;
            percolatedown(1, j - 1);
        }
    }
}
