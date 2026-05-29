import java.util.InputMismatchException;
import java.util.Scanner;

public class MainBai01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhập vào một số nguyên: ");
            int n = scanner.nextInt();

            if (n <= 0) {
                throw new IllegalArgumentException("Số nhập vào phải lớn hơn 0");
            }

            if (isPrime(n)) {
                System.out.println(n + " là số nguyên tố");
            } else {
                System.out.println(n + " không phải là số nguyên tố");
            }
        } catch (InputMismatchException e) {
            System.out.println("Dữ liệu nhập vào không phải số nguyên");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
