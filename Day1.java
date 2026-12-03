import java.util.*;
public class Day1 {
    public static void main(String ar[]) {
        Scanner sc = new Scanner(System.in);
        int freq[] = new int[1000];
        while(sc.hasNext()) {
            int x = sc.nextInt();
            freq[x]++;
        }
        List<int[]> l = new ArrayList<>();
        for(int i=0; i<1000; i++) {
            if(freq[i] == 0) continue;
            l.add(new int[]{i, freq[i]});
        }
        Collections.sort(l, (a, b) -> b[1] - a[1]);
        int part1 = l.get(0)[0] * l.get(1)[0] * l.get(2)[0];
        System.out.println(part1);

        int n = l.size();
        int part2 = l.get(n-1)[0] * l.get(n-2)[0] * l.get(n-3)[0];
        System.out.println(part2);
    }    
}
