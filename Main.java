import java.util.*;
public class Main{
     public class Pair implements Comparable<Pair> {
    int node;
    int cost;
    Pair(int node, int cost) {
        this.node = node;
        this.cost = cost;
    }
    @Override
    public int compareTo(Pair other) {
        return Integer.compare(this.cost, other.cost);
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
    public int compareTo(Triplet other) {
        if (this.cost != other.cost) {
            return Integer.compare(this.cost, other.cost);
        }
        return Integer.compare(this.stops, other.stops); // tie par kam stops pehle
    }
}
    static class arr {
        int UUID, MAX,arrival,power,amount,ans,min;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), k = sc.nextInt();
        List<arr> total = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            arr v = new arr();
            v.UUID = sc.nextInt();
            v.MAX = "AFPVN".indexOf(sc.next().charAt(0)) + 1;
            v.arrival = sc.nextInt();
            v.power = sc.nextInt();
            v.amount = sc.nextInt();
            v.ans = sc.nextInt();
            v.min = sc.nextInt();
            total.add(v);
        }

        Comparator<arr> order = Comparator.<arr>comparingInt(v -> v.MAX).thenComparingInt(v -> v.arrival).thenComparingInt(v -> v.UUID);
        TreeSet<arr>fastmove = new TreeSet<>(order);
        int[] MAXANS = new int[k + 1];
        int leftAmount = 0,left = 0;
        for (int t = 0; t<= 300;t++) {
            for (arr v : total)
                if (v.ans == -1 &&v.arrival == t)fastmove.add(v);
            for (arr v : total) {
                if (v.ans != -1 &&v.min == t){
                    MAXANS[v.ans] = t + v.power;
                    leftAmount = Math.max(leftAmount,t - v.arrival);
                }
            }
            leftAmount= Math.max(leftAmount, solve1(total,fastmove,MAXANS,t));
            left += solve2(fastmove, t);
        }
        System.out.println(leftAmount +" " +left);
    }
   public  static int solve1(List<arr>total,TreeSet<arr> fastmove, int[] MAXANS, int t) {
        int longest=0;
        for(int c = 1;c < MAXANS.length; c++){
            if(MAXANS[c]> t) continue;
            int nextRes=Integer.MAX_VALUE;
            for(arr v :total)
                if (v.ans == c && v.min > t)nextRes =Math.min(nextRes, v.min);
            Iterator<arr>brr = fastmove.iterator();
            while (brr.hasNext()) {
                arr v = brr.next();
                if (t+v.power <= nextRes){
                    MAXANS[c] = t + v.power;
                    longest=Math.max(longest, t- v.arrival);
                    brr.remove();
                    break;
                }
            }
        }
        return longest;
    }
    public static int solve2(TreeSet<arr> fastmove, int t) {
        int count = 0;
        Iterator<arr> brr = fastmove.iterator();
        while (brr.hasNext()) {
            arr v = brr.next();
            if (v.arrival + v.amount <= t) {
                brr.remove();
                count++;
            }
        }
        return count;
    }
}