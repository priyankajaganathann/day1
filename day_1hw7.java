import java.util.Scanner;

public class day_1hw7.java {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read principal, rate, and time
        int principal = sc.nextInt();
        int rate = sc.nextInt();
        int time = sc.nextInt();

        
        int simpleInterest = (principal * rate * time) / 100;

        
        System.out.println("Simple Interest = " + simpleInterest);

        sc.close();
    }
}