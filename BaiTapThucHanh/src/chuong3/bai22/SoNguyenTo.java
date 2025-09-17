package chuong3.bai22;

import java.util.Scanner;

public class SoNguyenTo {
	public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào một số nguyên dương: ");
        
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            
            if (isPrime(number)) {
                System.out.println(number + " là số nguyên tố.");
            } else {
                System.out.println(number + " không phải là số nguyên tố.");
            }
        } else {
            System.out.println("Đây không phải là một số nguyên hợp lệ.");
        }
        
        scanner.close();
    }
}
