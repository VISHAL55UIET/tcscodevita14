import java.util.*;
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int brr = sc.nextInt(), max = sc.nextInt(),min = sc.nextInt(),res = sc.nextInt();
        char[] chars = new char[brr * max];
        int go = 0;
        for(int i = 0; i < brr; i++) {
            String row = sc.next();
            for(int j = 0; j < max; j++) {
                chars[i * max + j] = row.charAt(j);
                if (row.charAt(j) == 'S') go = i * max + j;
            }
        }
        System.out.println(solve(brr, max, min, res, chars, go));
    }
   public static int[] ans;
   public  static int min;
   public static List<ArrayDeque<int[]>> list = new ArrayList<>();
   public static  int pending = 0;
   public static void push(int time, int minimumcell, int maxbat, int timeperiod, int clock) {
        int k = (((minimumcell *(min + 1) + maxbat)*3+timeperiod)*2)+(time & 1);
        if (clock >= ans[k]) return;
        list.get(time % 3).add(new int[]{minimumcell, maxbat, timeperiod, clock});
        pending++;
    }

   public static int solve(int brr,int max,int battery,int res,char[] chars, int go) {
        min = battery;
        ans =new int[brr*max*(min + 1) * 3 * 2];
        Arrays.fill(ans, Integer.MAX_VALUE);
        for (int i = 0; i <3; i++) list.add(new ArrayDeque<>());
        int[] dr = {-1, 1,0, 0};
        int[] dc = {0, 0, -1,1};
        push(0, go, min, 0, 0);
        for(int t = 0;pending>0; t++) {
            ArrayDeque<int[]>q = list.get(t % 3);
            while (!q.isEmpty()) {
                int[]cur = q.poll();
                pending--;
                int minimumcell =cur[0],maxbat = cur[1], timeperiod = cur[2], clock = cur[3];
                int k = (((minimumcell * (min + 1)+ maxbat) *3 + timeperiod)* 2)+ (t & 1);
                if (clock >= ans[k])continue;
                ans[k] = clock;
                int nextClock = timeperiod ==0 ? 0 : clock + 1;
                if (nextClock <= res) {
                    push(t + 1, minimumcell,maxbat, timeperiod, nextClock);
                    if (chars[minimumcell] =='C') push(t + 1, minimumcell, min, timeperiod, nextClock);
                }
                int r = minimumcell / max, c = minimumcell % max;
                for (int d = 0; d <4;d++) {
                    int nr = r + dr[d],nc = c + dc[d];
                    if (nr < 0 || nc < 0 || nr >= brr ||nc >= max) continue;
                    int next = nr*max + nc;
                    char ch = chars[next];
                    if(ch == '#')continue;
                    if(ch =='G' &&(t & 1) == 1)continue;
                    if(ch == 'W'&&timeperiod != 0)continue;
                    if(ch =='D'&&timeperiod == 1)continue;
                    int directon =ch == 'X' ? 2 : 1;
                    int money =ch== 'W' ? 2 : 1;
                    if (maxbat< money)continue;
                    int run = timeperiod ==0 ? 0 :clock + directon;
                    if(run >res)continue;
                    if(ch == 'D' && timeperiod== 2)return t + 1;
                    int nextPeriod = timeperiod;
                    if(timeperiod== 0 && ch =='P')nextPeriod = 1;
                    else if(timeperiod == 1 &&ch == 'H')nextPeriod = 2;
                    push(t +directon, next, maxbat- money,nextPeriod, run);
                }
            }
        }
        return -1;
    }
}