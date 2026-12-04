import java.util.*;
public class Day4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> codes = new ArrayList<>();
        while(sc.hasNext()) {
            String s = sc.nextLine();
            codes.add(s);
        }
        int part1 = 0;
        for(String code : codes) {
            int n = code.length();
            for(int len = 1; len <= n; len++) {
                char pos[] = new char[len];
                Arrays.fill(pos, '.');
                boolean good = true;
                for(int i=0; i<n; i++) {
                    char ch = code.charAt(i);
                    if(ch == '?') continue;
                    int p = i % len;
                    if(pos[p] == '.' || pos[p] == ch) {
                        pos[p] = ch;
                    } else {
                        good = false;
                        break;
                    }
                }
                if(good) {
                    part1 += len;
                    break;
                }
            }
        }
        System.out.println(part1);

        StringBuilder sb = new StringBuilder();
        for(String code : codes) {
            for(char ch : code.toCharArray()) {
                sb.append(ch);
            }
        }

        int part2 = 0;
        int n = sb.length();
        for(int len = 1; len <= n; len++) {
            char pos[] = new char[len];
            Arrays.fill(pos, '.');
            boolean good = true;
            for(int i=0; i<n; i++) {
                char ch = sb.charAt(i);
                if(ch == '?') continue;
                int p = i % len;
                if(pos[p] == '.' || pos[p] == ch) {
                    pos[p] = ch;
                } else {
                    good = false;
                    break;
                }
            }
            if(good) {
                part2 += len;
                break;
            }
        }
        System.out.println(part2);
    }
}