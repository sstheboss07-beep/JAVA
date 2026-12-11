import java.util.*;
public class ICPCcode4S {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int count = 0;
        int start = 0;
        int ans = 0;

        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'L')
                count--;
            else
                count++;

            if (count == 0) {
                list.add(s.substring(start, i + 1));
                ans++;
                start = i + 1;
            }
        }

        System.out.println(ans);

        for (String str : list) {
            System.out.print(str + " ");
        }
    }
}