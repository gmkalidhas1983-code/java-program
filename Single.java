import java.util.Scanner;

public class Single{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter employee ID:");
        String str ;
        str = sc.nextLine();
        for (int i =1; i < str.length(); i++) {
            int count = 0;
            for (int j = i+1; j < str.length(); j++) {
                 if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.print(str.charAt(i));
            }
        }
        sc.close();
    }
}
