import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] a = new int[n];
        for (int i = 1; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int curr = 1;
        while (curr < t) {
            curr += a[curr];
        }
        System.out.println(curr == t ? "YES" : "NO");
    }
}