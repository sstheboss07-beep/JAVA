import java.util.*;
public class ICPCcode4U {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();

        int e = 0, g = 0, y = 0, p = 0, t = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == 'e') e++;
            else if(ch == 'g') g++;
            else if(ch == 'y') y++;
            else if(ch == 'p') p++;
            else if(ch == 't') t++;
        }

        int ans = Math.min(e, Math.min(g, Math.min(y, Math.min(p, t))));

        System.out.println(ans);
    }
}