import java.util.Arrays;

public class NDegraus {

    public int nDegraus(int n, int[] table) {

        if (n == 0 || n == 1) {
            return 1;
        }

        if (table[n] != -1) {
            return table[n];
        }

        table[n] = nDegraus(n - 1, table) + nDegraus(n - 2, table);
        return table[n];
    }

    static void main() {
        NDegraus algorithm = new NDegraus();

        int n = 3;
        int[] table = new int[n + 1];
        Arrays.fill(table, -1);

        System.out.println(algorithm.nDegraus(n, table));
    }

}
