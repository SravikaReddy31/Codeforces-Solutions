import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] boys = new int[n];
        for(int i=0;i<n;i++) {
            boys[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        int[] girls = new int[m];
        for(int i=0;i<m;i++) {
            girls[i] = sc.nextInt();
        }
        Arrays.sort(boys);
        Arrays.sort(girls);
        int b = 0;
        int g = 0;
        int count = 0;
        while(b<boys.length && g<girls.length) {
            if(Math.abs(boys[b] - girls[g]) <= 1) {
                count++;
                b++;
                g++;
            } else if(boys[b] < girls[g]) {
                b++;
            } else {
                g++;
            }
        }
        System.out.println(count);
    }
}