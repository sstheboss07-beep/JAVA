import java.util.*;
public class ICPCcode4O {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                ans.append((char)('a' + i));
                freq[i]--;
            }
        }

        System.out.println(ans);
        sc.close();
    }
}
