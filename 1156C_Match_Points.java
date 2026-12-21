import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int z = sc.nextInt();
 
        int[] arr = new int[n];
 
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
 
        Arrays.sort(arr);
 
        int count = 0;
        int i = 0;
 
        for (int j = n / 2; j < n && i < n / 2; j++) {
            if (arr[j] - arr[i] >= z) {
                count++;
                i++;
            }
        }
 
        System.out.println(count);
    }
}