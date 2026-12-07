import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<Integer> numbers = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("Test_Numbers.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            numbers.add(Integer.parseInt(line.trim()));
        }
        br.close();
        Binary_search_tree b = null;
        AVL_tree a = null;
        long bstt = 0;
        long avlt = 0;
        int first = -1;

        for (int i = 0; i < numbers.size(); ++i) {
            int value = numbers.get(i);
            long bst = Binary_search_tree.counter;
            if (b == null) {
                b = new Binary_search_tree(value);
            } else {
                b.insert(value);
            }
            long o = Binary_search_tree.counter - bst;
            long avl = AVL_tree.counter;
            if (a == null) {
                a = new AVL_tree(value);
            } else {
                a= a.insert(value);
            }
            long p = AVL_tree.counter - avl;

            bstt = bstt + o;
            avlt = avlt + p;
            if (first == -1 && p < o) {
                first = i + 1;
            }
        }
        System.out.println("First insertion where AVL is lesser : " + first);
        System.out.println("Total Binary Search Tree operations : " + bstt);
        System.out.println(" TotalAVL Tree operations : " + avlt);
    }
}
