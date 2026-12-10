import java.util.*;
public class ICPCcode4R {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        String input = sc.next();

        StringBuilder sb = new StringBuilder(input);
        long score = 0;

        for (int i = 0; i < sb.length(); i++) {
            char current = sb.charAt(i);

            switch (current) {
                case 'V':
                    score += 5;
                    break;

                case 'W':
                    score += 2;
                    break;

                case 'X':
                    if (i + 1 < sb.length()) {
                        i++;
                    }
                    break;

                case 'Y':
                    if (i + 1 < sb.length()) {
                        sb.append(sb.charAt(i + 1));
                        i++;
                    }
                    break;

                case 'Z':
                    if (i + 1 < sb.length()) {
                        char next = sb.charAt(i + 1);
                        if (next == 'V') {
                            score /= 5;
                            i++;
                        } else if (next == 'W') {
                            score /= 2;
                            i++;
                        }
                    }
                    break;
            }
        }

        System.out.println(score);
        sc.close();
    }
}