import java.util.*;
public class ICPCcode4W {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        String s = sc.next();
 
        String Original = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String Key = "PgEfTYaWGHjDAmxQqFLRpCJBownyUKZXkbvzIdshurMilNSVOtec#@_!=.+-*/";
 
        StringBuilder sb = new StringBuilder();
 
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
 
            if (n == 1) {
                int index = Original.indexOf(ch);
                sb.append(Key.charAt(index));
            } else {
                int index = Key.indexOf(ch);
                sb.append(Original.charAt(index));
            }
        }
 
        System.out.println(sb);
    }
}
