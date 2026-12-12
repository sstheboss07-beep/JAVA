import java.util.*;
public class ICPCcode4S {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int count = 0;
        int start = 0;
        int ans = 0;

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'L')
                count++;
            else
                count--;

            if (count == 0) {
                ans++;
                result.append(s.substring(start, i + 1)).append("\n");
                start = i + 1;
            }
        }

        System.out.println(ans + "\n" + result.toString().trim());
    }
}