import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int left = 0;
            int right = n - 1;
            int count = 0;
            while(left < right) {
                while(left < n && arr[left] == 0) {
                    left++;
                }
                while(right >= 0 && arr[right] == 1) {
                    right--;
                }
                if(left < right) {
                    count++;
                    left++;
                    right--;
                }
            }
            System.out.println(count);
            t--;
        }
    }
}