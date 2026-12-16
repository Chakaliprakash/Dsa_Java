import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt(), m = sc.nextInt();
            int[] a = new int[n], b = new int[m];
 
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < m; i++) b[i] = sc.nextInt();
 
            Arrays.sort(a);
            Arrays.sort(b);
 
            System.out.println(solve(a, b, n, m) ? "YES" : "NO");
        }
        sc.close();
    }
 
    static boolean solve(int[] a, int[] b, int n, int m) {
        if (n < 2 * m) return false;
 
        int p = 0;
 
        for (int i = 0; i < m; i++) {
            while (p < n && a[p] < b[i]) p++;
            if (p < i + 1) return false;
        }
 
        p = n - 1;
 
        for (int i = m - 1; i >= 0; i--) {
            while (p >= 0 && a[p] > b[i]) p--;
            if (n - 1 - p < m - i) return false;
        }
 
        return true;
    }
}