import java.util.Scanner;
public class ICPCcode4T {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String str = s.substring(s.indexOf("?") + 1);

        String[] arr = str.split("&");

        for (int i = 0; i < arr.length; i++) {
            String[] ans = arr[i].split("=", 2);

            System.out.println(ans[0] + ": " + ans[1]);
        }
    }
}

