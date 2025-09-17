package chuong3.bai25;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TongNguyenToNhoHonN {
	public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = 0;
        long tongNguyenTo = 0; // Sử dụng long để chứa tổng có thể lớn

        // Nhập N từ người dùng và kiểm tra tính hợp lệ
        while (true) {
            System.out.print("Nhập một số nguyên dương N: ");
            try {
                N = scanner.nextInt();
                if (N <= 2) { // Các số nguyên tố nhỏ nhất là 2, 3...
                    System.out.println("N phải lớn hơn 2 để có số nguyên tố nhỏ hơn nó. Vui lòng nhập lại.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên dương.");
                scanner.next();
            }
        }

        // Duyệt từ 2 đến N-1 để tìm các số nguyên tố và tính tổng
        for (int i = 2; i < N; i++) {
            if (isPrime(i)) {
                tongNguyenTo += i;
            }
        }

        System.out.println("Tổng các số nguyên tố nhỏ hơn " + N + " là: " + tongNguyenTo);

        scanner.close();
    }
}
