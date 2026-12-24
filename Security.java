import java.util.Scanner;

class PhoneSecurity {

    String password = "906035";
    int attempts = 3;

    PhoneSecurity() {
        System.out.println("Welcome to Phone Security");
    }

    void unlock() {
        Scanner sc = new Scanner(System.in);

        while (attempts > 0) {
            System.out.print("Enter Password: ");
            String pass = sc.next();

            if (pass.equals(password)) {
                System.out.println("Phone Unlocked Successfully!");
                return;
            } else {
                attempts--;
                System.out.println("Wrong Password!");
                System.out.println("Try Again!!...");
                System.out.println("Attempts Left: " + attempts);
            }
        }

        System.out.println("Phone Locked!");
    }
}
public class Security{
    public static void main(String[] args) {
        PhoneSecurity p = new PhoneSecurity();
        p.unlock();
    }
}
