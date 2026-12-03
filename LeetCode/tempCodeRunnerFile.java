import java.util.Scanner;

public class Squ_x {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        long i=0;
        long x=0;
        while (x<=a) {
            x = i*i;
            i++;
        }
        System.out.print(i-2);
    }
}
