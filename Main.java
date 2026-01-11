import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int gear = sc.nextInt();
        boolean brakeApplied = sc.nextBoolean();

        int speed = 0;

        if (!brakeApplied) {
            if (gear == 1) speed = 20;
            else if (gear == 2) speed = 40;
            else if (gear == 3) speed = 60;
            else if (gear == 4) speed = 80;
            else if (gear == 5) speed = 100;
        } else {
            speed = 0;
        }

        System.out.println(speed);

        sc.close();
    }
}
