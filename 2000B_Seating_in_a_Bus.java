import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            boolean[] occupied = new boolean[n + 2];
            boolean valid = true;
            int i = 0;
            while (i < n) {
                int seat = sc.nextInt();
                if (i == 0) {
                    occupied[seat] = true;
                } else {
                    if (!occupied[seat - 1] && !occupied[seat + 1]) {
                        valid = false;
                    }
                    occupied[seat] = true;
                }
                i++;
            }
            System.out.println(valid ? "YES" : "NO");
        }
 
        sc.close();
    }
}