import java.util.Scanner;

public class problemS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int j = 1; j <= t; j++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int sum = 0;
            if (x > y) {
                for (int i = y + 1; i < x; i++) {
                    if (i % 2 != 0) {
                        sum = sum + i;
                    }
                }
            } 
            else {
                for (int i = x + 1; i < y; i++) {
 
                    if (i % 2 != 0) {
                        sum = sum + i;
                    }
                }
            }
            System.out.println(sum);
        }
        sc.close();
    }
}
