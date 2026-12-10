import java.util.BitSet;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        BitSet b1 = new BitSet(n);
        BitSet b2 = new BitSet(n);
        BitSet[] bs = new BitSet[3];
        bs[1] = b1;
        bs[2] = b2;

        for (int i = 0; i < m; i++) {
            String op = sc.next();
            int x = sc.nextInt();
            int y = sc.nextInt();

            if (op.equals("AND")) {
                bs[x].and(bs[y]);
            } else if (op.equals("OR")) {
                bs[x].or(bs[y]);
            } else if (op.equals("XOR")) {
                bs[x].xor(bs[y]);
            } else if (op.equals("FLIP")) {
                bs[x].flip(y);
            } else if (op.equals("SET")) {
                bs[x].set(y);
            }
            System.out.println(b1.cardinality() + " " + b2.cardinality());
        }
    }
}
