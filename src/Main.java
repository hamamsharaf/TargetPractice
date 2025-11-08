import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        for (int test = 0; test < t; test++) {
            int score = 0;
            for (int i = 0; i < 10; i++) {
                String s = scanner.nextLine();
                for (int j = 0; j < 10; j++) {
                    if (s.charAt(j) == 'X') {
                        // حساب المسافة من الحواف
                        int minDist = Math.min(Math.min(i, 9-i), Math.min(j, 9-j));
                        score += minDist + 1;
                    }
                }
            }
            System.out.println(score);
        }
        scanner.close();
    }
}