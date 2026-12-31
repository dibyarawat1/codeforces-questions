import java.io.*;
import java.util.*;

public class T_primes {
    static final int max = 1_000_000;
    static boolean[] isprime = new boolean[max + 1];

    public static void main(String[] args) throws Exception {
        isPrime(max);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String first = br.readLine();
        if (first == null) return;
        long n = Long.parseLong(first.trim());

        StringBuilder out = new StringBuilder();
        while (n > 0) {
            if (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                continue;
            }
            long x = Long.parseLong(st.nextToken());
            out.append(isTprime(x) ? "YES" : "NO").append('\n');
            n--;
        }
        System.out.print(out.toString());
    }

    static boolean isTprime(long x) {
        long start = 0;
        long end = Math.min(x, max);
        while (start <= end) {
            long mid = start + (end - start) / 2;
            long sq = mid * mid;
            if (sq == x) {
                return mid <= max && isprime[(int) mid];
            } else if (sq < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return false;
    }

    static void isPrime(long num) {
        Arrays.fill(isprime, true);
        isprime[0] = false;
        isprime[1] = false;
        for (int i = 2; (long) i * i <= num; i++) {
            if (isprime[i]) {
                for (long j = (long) i * i; j <= num; j += i) {
                    isprime[(int) j] = false;
                }
            }
        }
    }
}