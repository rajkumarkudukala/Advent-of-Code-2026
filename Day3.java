import java.util.*;
public class Day3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<char[]> grid = new ArrayList<>();
        while(sc.hasNext()) {
            grid.add(sc.nextLine().toCharArray());
        }
        int n = grid.size();
        int m = grid.get(0).length;
        int part1 = 0;
        for(int x=0; x<n; x++) {
            for(int y=0; y<m; y++) {
                for(int len=2; x+len<=n && y+len<=m; len++) {
                    if(grid.get(x)[y] == '#' && grid.get(x)[y+len-1] == '#' && grid.get(x+len-1)[y] == '#' && grid.get(x+len-1)[y+len-1] == '#') {
                        part1++;
                    }
                }
            }
        }
        System.out.println(part1);

        int part2 = 0;
        for(int x=0; x<n; x++) {
            for(int y=0; y<m; y++) {
                for(int len=2; x+len<=n && y+len<=m; len++) {
                    for(int rot=0; x-rot >= 0 && y+len-1+rot < m; rot++) {
                        if(grid.get(x)[y] == '#' && grid.get(x-rot)[y+len-1] == '#' && grid.get(x+len-1)[y+rot] == '#' && grid.get(x+len-1-rot)[y+len-1+rot] == '#') {
                            //System.out.println(x+" "+y+" "+rot);
                            part2++;
                        }
                    }
                }
            }
        }
        System.out.println(part2);
    }
}