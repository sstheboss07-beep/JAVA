import java.util.Scanner;

public class Digit_Divide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);{
            int num = sc.nextInt();
            int temp = num;
            int digit = 0;
            for(int i=0; temp>0; i++){
               int  rem = temp%10;

                if(rem!=0 && num%rem==0){
                    digit = digit+1;
                }
                temp = temp/10;
            }
            System.out.println(digit);
        }
    }
}