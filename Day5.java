import java.util.*;
public class Day5 {

    static List<Integer> append, mul, div;
    static List<int[]> replace;
    static boolean oct, bksp;

    static Set<Integer> seen;

    static void part1(int i, int num) {
        seen.add(num);
        if(i == 3) return;
        if(oct) {
            String o = Integer.toOctalString(num);
            int n = Integer.parseInt(o);
            part1(i+1, n);
        }
        if(bksp) {
            part1(i+1, num/10);
        }
        for(int m : mul) {
            part1(i+1, num * m);
        }
        for(int d : div) {
            part1(i+1, num / d);
        }
        for(int a : append) {
            String s = a+"";
            int n = s.length();
            int t = num;
            for(int j=0; j<n; j++) t *= 10;
            t += a;
            part1(i+1, t);
        }
        for(int rep[] : replace) {
            String a = rep[0]+"";
            String b = rep[1]+"";
            String s = num+"";
            s = s.replace(a, b);
            part1(i+1, Integer.parseInt(s));
        }
    }

    static void part2(int i, int num, Map<Integer, Integer> moves) {
        if(num > 9999) return;
        seen.add(num);
        if(moves.getOrDefault(num, Integer.MAX_VALUE) <= i) return;
        else moves.put(num, i);

        if(oct) {
            String o = Integer.toOctalString(num);
            int n = Integer.parseInt(o);
            part2(i+1, n, moves);
        }
        if(bksp) {
            part2(i+1, num/10, moves);
        }
        for(int m : mul) {
            part2(i+1, num * m, moves);
        }
        for(int d : div) {
            part2(i+1, num / d, moves);
        }
        for(int a : append) {
            String s = a+"";
            int n = s.length();
            int t = num;
            for(int j=0; j<n; j++) t *= 10;
            t += a;
            part2(i+1, t, moves);
        }
        for(int rep[] : replace) {
            String a = rep[0]+"";
            String b = rep[1]+"";
            String s = num+"";
            s = s.replace(a, b);
            part2(i+1, Integer.parseInt(s), moves);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String buttons[] = s.split(" ");
        append = new ArrayList<>();
        mul = new ArrayList<>();
        div = new ArrayList<>();
        replace = new ArrayList<>();
        seen = new HashSet<>();
        oct = false;
        bksp = false;
        for(int i=0; i<buttons.length; i++) {
            int n = buttons[i].length();
            buttons[i] = buttons[i].substring(1, n-1);
            n -= 2;
            if(buttons[i].equals("oct")) oct = true;
            else if(buttons[i].equals("bksp")) bksp = true;
            else if(buttons[i].contains("*")) {
                int d = 0;
                for(int j=1; j<n; j++) {
                    char ch = buttons[i].charAt(j);
                    d *= 10;
                    d += ch - '0';
                }
                mul.add(d);
            } else if(buttons[i].contains("/")) {
                int d = 0;
                for(int j=1; j<n; j++) {
                    char ch = buttons[i].charAt(j);
                    d *= 10;
                    d += ch - '0';
                }
                div.add(d);
            } else if(buttons[i].contains("->")) {
                String[] nums = buttons[i].split("->");
                int A = 0;
                for(char ch : nums[0].toCharArray()) {
                    A *= 10;
                    A += ch - '0';
                }
                int B = 0;
                for(char ch : nums[1].toCharArray()) {
                    B *= 10;
                    B += ch - '0';
                }
                replace.add(new int[]{A, B});
            } else {
                int d = 0;
                for(char ch : buttons[i].toCharArray()) {
                    d *= 10;
                    d += ch - '0';
                }
                append.add(d);
            }
        }
        part1(0, 0);
        int sum = 0;
        for(int d : seen) sum += d;
        System.out.println(sum);

        seen = new HashSet<>();
        Map<Integer, Integer> moves = new HashMap<>();
        sum = 0;
        part2(0, 0, moves);
        for(int d : seen) sum += d;
        System.out.println(sum);
        //System.out.println(moves);
    }
}
