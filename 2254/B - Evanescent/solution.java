import java.io.*;
import java.util.*;
 
public class Compressed_Length {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        
        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
            out.append(solve(n, s)).append('
');
        }
        System.out.print(out);
    }
 
    private static int solve(int n, String s) {
        int groups = 1;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) != s.charAt(i - 1)) groups++;
        }
 
        int ans = Integer.MAX_VALUE;
        // Only delete indices 1 to n - 2 (0-based)
        for (int i = 1; i < n - 1; i++) {
            int curr = groups;
            if (s.charAt(i - 1) != s.charAt(i)) curr--;
            if (s.charAt(i) != s.charAt(i + 1)) curr--;
            if (s.charAt(i - 1) != s.charAt(i + 1)) curr++;
            ans = Math.min(ans, curr);
        }
        return ans;
    }
}