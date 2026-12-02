import java.util.*;
public class ICPCcode4L  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        String s = sc.next();
        while(q-->0){
            String a =sc.next();
            if(a.equals("pop_back")){
                s = s.substring(0,s.length()-1);
            }
            else if(a.equals("back")){
                System.out.println(s.charAt(s.length()-1));
            }
            else if(a.equals("front")){
                System.out.println(s.charAt(0));
            }
            else if(a.equals("sort")){
                int l = sc.nextInt();
                int r = sc.nextInt();
                if(l>r){
                    int temp = l;
                    l = r;
                    r = temp;
                }
                char[] arr = s.toCharArray();
                Arrays.sort(arr,l-1, r);
                s = new String(arr);
            }
            else if(a.equals("reverse")){
                int l = sc.nextInt();
                int r = sc.nextInt();
                if(l>r){
                    int temp = l;
                    l = r;
                    r = temp;
                }
                char[] arr = s.toCharArray();
                int left = l-1;
                int right = r-1;
                while(left<right){
                    char temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    left++;
                    right--;
                }
            }
        }
    }
}

/*import java.util.*;

public class ICPCcode4L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        String s = sc.next();

        while (q-- > 0) {
            String a = sc.next();

            if (a.equals("pop_back")) {
                s = s.substring(0, s.length() - 1);
            }

            else if (a.equals("back")) {
                System.out.println(s.charAt(s.length() - 1));
            }

            else if (a.equals("front")) {
                System.out.println(s.charAt(0));
            }

            else if (a.equals("sort")) {
                int l = sc.nextInt();
                int r = sc.nextInt();

                if (l > r) {
                    int temp = l;
                    l = r;
                    r = temp;
                }

                char[] arr = s.toCharArray();
                Arrays.sort(arr, l - 1, r);

                s = new String(arr);
            }

            else if (a.equals("reverse")) {
                int l = sc.nextInt();
                int r = sc.nextInt();

                if (l > r) {
                    int temp = l;
                    l = r;
                    r = temp;
                }

                char[] arr = s.toCharArray();

                int left = l - 1;
                int right = r - 1;

                while (left < right) {
                    char temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;

                    left++;
                    right--;
                }

                s = new String(arr);
            }

            else if (a.equals("print")) {
                int pos = sc.nextInt();
                System.out.println(s.charAt(pos - 1));
            }

            else if (a.equals("substr")) {
                int l = sc.nextInt();
                int r = sc.nextInt();

                System.out.println(s.substring(l - 1, r));
            }

            else if (a.equals("push_back")) {
                char x = sc.next().charAt(0);
                s = s + x;
            }
        }
    }
} */
