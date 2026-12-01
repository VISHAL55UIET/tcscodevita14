import java.util.*;

public class Building {
    public class Pair implements Comparable<Pair> {
    String word;
    int freq;
    Pair(String word, int freq) {
        this.word = word;
        this.freq = freq;
    }
    @Override
    public int compareTo(Pair p) {
        if (this.freq != p.freq) {
            return Integer.compare(this.freq, p.freq);
        }
        return p.word.compareTo(this.word); 
    }
}
public class Triplet implements Comparable<Triplet> {
    int node;
    int cost;
    int stops;
    Triplet(int node, int cost, int stops) {
        this.node = node;
        this.cost = cost;
        this.stops = stops;
    }
    @Override
    public int compareTo(Triplet t) {
        if (this.cost != t.cost) {
            return Integer.compare(this.cost, t.cost); 
        }
        return Integer.compare(this.stops, t.stops); 
    }
}
   public  static long solve1(int[][] ans, int[][] arr, int brr, int min) {
    ArrayList<Integer>list =  new ArrayList<>();
        long total = 0;
        for (int b = 1; b <= brr; b++) {
            int balance = 0;
            int need = 0;
            for (int t = 1; t < min; t++) {
                balance += ans[t][b];
                need = Math.max(need, balance);
                balance -= arr[t][b];
            }
            total += need;
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int brr = sc.nextInt(),max = sc.nextInt(),min = sc.nextInt();
        int[][] ans = new int[min][brr + 1];
        int[][] arr = new int[min][brr + 1];
        for (int i = 0; i < max; i++) {
            int result = 0; 
            for (int j = 0; j < min; j++) {
                int instant = sc.nextInt();
                if (instant == 0) continue;
                if (result != 0 && result != instant) {
                    ans[j][result]++;
                    arr[j][instant]++;
                }
                result = instant;
            }
        }
        System.out.println(solve1(ans, arr, brr, min));
    }
}