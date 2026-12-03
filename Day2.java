import java.util.*;
public class Day2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Map<Character, Integer> map = new HashMap<>(Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5
        ));
        int curr = 0;
        int total = 0;
        int freq[] = new int[6];
        for(char ch : s.toCharArray()) {
            int need = map.get(ch);
            freq[need]++;
            curr = (curr + 1) % 6;
            total++;
            while(curr != need) {
                curr = (curr + 1) % 6;
                total++;
            }
            //System.out.println(need+" "+curr+" "+total);
        }
        System.out.println(total);
        int prev = 6;
        int part2 = freq[0] * 6;
        for(int i=5; i>0; i--) {
            if(freq[i] == 0) continue;
            part2 += (i - prev + 6) % 6;
            part2 += (freq[i] - 1) * 6;
            prev = i;
        }
        System.out.println(part2);
    }
}
