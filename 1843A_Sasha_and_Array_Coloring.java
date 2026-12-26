import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            int left = 0;
            int right = arr.length-1;
            int sum = 0;
            while(left < right) {
                int diff = arr[right] - arr[left];
                sum += diff;
                left++;
                right--;
            }
            t--;
            System.out.println(sum);
        }
    }
}