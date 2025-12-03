import java.util.*;
import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(new File("src/data.txt"));
        String line = in.nextLine();
        long total = 0;

        String[] array = line.split(",");
        for (int i = 0; i < array.length; ++i) {
            long first = Long.parseLong(array[i].substring(0, array[i].indexOf("-")));
            long second = Long.parseLong(array[i].substring(array[i].indexOf("-") + 1));

            for (long j = first; j <= second; ++j) {
                String num = String.valueOf(j);
                if (num.length() % 2 == 0) {
                    if (num.substring(0, num.length() / 2).equals(num.substring(num.length() / 2))) {
                        total += j;
                    }
                }
            }

        }
        System.out.println(total);
    }
}
