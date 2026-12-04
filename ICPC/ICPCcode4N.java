import java.util.*;
public class ICPCcode4N {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int count = 0;
        char prev = ' ';

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) != prev) {
                count++;
                prev = s.charAt(i);
            }
        }

        System.out.println(count);
    }
}