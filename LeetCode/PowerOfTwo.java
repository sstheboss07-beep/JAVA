public class PowerOfTwo {
    public static boolean poweroftwo(int n) {
        if(n <= 0){
            return n == 0;   // return false;
        }
        while( n%2 == 0 ){
            n = n/2;
        }
        return n == 1;
    }
    public static void main(String[] args) {
        System.out.println(poweroftwo(8));
    }
}
