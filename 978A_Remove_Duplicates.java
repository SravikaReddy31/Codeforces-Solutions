import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--) {
            if(!set.contains(arr[i])) {
                set.add(arr[i]);
                al.add(arr[i]);
            }
        }
        Collections.reverse(al);
        System.out.println(al.size());
        for(int x : al) {
            System.out.print(x + " ");
        }
    }
}