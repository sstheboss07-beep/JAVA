import java.util.Scanner;
public class ICPCcode4P {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int count = 0;
        boolean word = false;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            boolean isword = (ch >= 'a' && ch <= 'z' ||
                              ch >= 'A' && ch <= 'Z');

            if(isword) {
                if(!word) {
                    count++;
                    word = true;
                }
            }
            else {
                word = false;
            }
        }

        System.out.println(count);
    }
}