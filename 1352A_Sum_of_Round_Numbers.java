import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=1;i<=t;i++) {
            int n = sc.nextInt();
            int[] ans = new int[5];
            int count = 0;
            int base = 10;
            while(n > 0) {
                int rem = n % base;
                if(rem != 0) {
                    ans[count] = rem;
                    count++;
                    n = n-rem;
                }
                base = base*10;
            }
            System.out.println(count);
            for(int j=0;j<count;j++) {
                System.out.println(ans[j] + " ");
            }
            System.out.println();
        }
    }
}