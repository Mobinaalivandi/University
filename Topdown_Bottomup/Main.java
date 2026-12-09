import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<Integer> numbers = new ArrayList<>();
        HashSet<Integer> s = new HashSet<>();
        BufferedReader br = new BufferedReader(new FileReader("Test_Numbers.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            int x = (Integer.parseInt(line.trim()));
            if(s.add(x)) {
                numbers.add(x);
            }
        }
        br.close();
        int[] array = new int[numbers.size()];
        for (int i = 0; i < array.length; ++i) {
            array[i] = numbers.get(i);
        }
        Topdown topdown = new Topdown(array.length);
        for (int i = 0; i < array.length; ++i) {
            topdown.insert(array[i]);
        }
        topdown.heapsort();
        long tdT = topdown.counter;
        System.out.println("Number of Topdown's operations :" + tdT);
        Bottomup bottomup = new Bottomup(array);
        bottomup.heapsort();
        long buT = bottomup.counter;
        System.out.println("Number of Bottomup's operations :" + buT);

        if (tdT > buT) {
            System.out.println("Topdown has more operations :" + tdT);
        } else if (tdT  < buT) {
            System.out.println("Bottomup has more operations:" + buT);
        } else {
            System.out.println(" Topdown and Bottoup have equal operations :" + tdT);
        }
    }
}
