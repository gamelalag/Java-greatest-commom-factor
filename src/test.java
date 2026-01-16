import java.util.Scanner;

public class test {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input a number 1 :");
        int a = scanner.nextInt();
        System.out.println("Input a number 2 :");
        int b = scanner.nextInt();
        while (b!=0){
            int sodu = a % b;
            a =b;
            b = sodu;
        }
        System.out.println("UCLN :" +a);
    }
}
