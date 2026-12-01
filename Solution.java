import java.util.*;

public class Solution {
    static class State {
        int time;
        int cell;
        int battery;
        int period;
        int clock;
        State(int time, int cell, int battery, int period, int clock) {
            this.time = time;
            this.cell = cell;
            this.battery = battery;
            this.period = period;
            this.clock = clock;
        }
    }
    public static int solve(int brr, int max, int battery, int res,
                            char[] chars, int go) {

        int[][][] dist = new int[brr * max][battery + 1][3 * 2];
        for (int[][] arr : dist) {
            for (int[] a : arr) {
                Arrays.fill(a, Integer.MAX_VALUE);
            }
        }
        PriorityQueue<State> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.time, b.time)
        );
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        pq.offer(new State(0, go, battery, 0, 0));

        while (!pq.isEmpty()) {

            State cur = pq.poll();

            int time = cur.time;
            int cell = cur.cell;
            int bat = cur.battery;
            int period = cur.period;
            int clock = cur.clock;
            int key = period * 2 + (time & 1);
            if (clock >= dist[cell][bat][key]) {
                continue;
            }
            dist[cell][bat][key] = clock;
            int nextClock = period == 0 ? 0 : clock + 1;
            if (nextClock <= res) {
                pq.offer(new State(time + 1, cell, bat, period, nextClock));
                if (chars[cell] == 'C') {
                    pq.offer(new State(time + 1, cell, battery, period, nextClock));
                }
            }

            int r = cell / max;
            int c = cell % max;

            for (int d = 0; d < 4; d++) {

                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nc < 0 || nr >= brr || nc >= max) {
                    continue;
                }
                int next = nr * max + nc;
                char ch = chars[next];
                if (ch == '#') continue;
                if (ch == 'G' && (time & 1) == 1) continue;
                if (ch == 'W' && period != 0) continue;
                if (ch == 'D' && period == 1) continue;
                int direction = ch == 'X' ? 2 : 1;
                int money = ch == 'W' ? 2 : 1;
                if (bat < money) continue;
                int run = period == 0 ? 0 : clock + direction;
                if (run > res) continue;
                
                if (ch == 'D' && period == 2) {
                    return time + direction;
                }
                int nextPeriod = period;
                if (period == 0 && ch == 'P') {
                    nextPeriod = 1;
                } else if (period == 1 && ch == 'H') {
                    nextPeriod = 2;
                }
                pq.offer(new State(
                    time + direction,
                    next,
                    bat - money,
                    nextPeriod,
                    run
                ));
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int brr = sc.nextInt();
        int max = sc.nextInt();
        int min = sc.nextInt();
        int res = sc.nextInt();
        char[] chars = new char[brr * max];
        int go = 0;
        for (int i = 0; i < brr; i++) {
            String row = sc.next();
            for (int j = 0; j < max; j++) {
                chars[i * max + j] = row.charAt(j);
                if (row.charAt(j) == 'S') {
                    go = i * max + j;
                }
            }
        }
        System.out.println(solve(brr, max, min, res, chars, go));
    }
}