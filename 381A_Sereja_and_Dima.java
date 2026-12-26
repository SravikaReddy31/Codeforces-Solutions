import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        int sereja = 0;
        int dima = 0;
        int i=0;
        int left = 0;
        int right = arr.length-1;
        while(left <= right) {
            int j=0;
            if(arr[left] > arr[right]) {
                j += arr[left];
                left++;
            } else {
                j += arr[right];
                right--;
            }
            if(i % 2 == 0) {
                sereja += j;
            } else {
                dima += j;
            }
            i++;
        }
        int[] ans = new int[2];
        ans[0] = sereja;
        ans[1] = dima;
        for(int x : ans) {
            System.out.print(x + " ");
        }
    }
}