package chuong3.bai24;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TinhTongNSoNguyen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = 0;
        long tong = 0; // Sử dụng long để tránh tràn số nếu tổng quá lớn

        // Bước 1: Nhập số lượng số nguyên N
        while (true) {
            System.out.print("Nhập số lượng số nguyên (N) bạn muốn tính tổng: ");
            try {
                N = scanner.nextInt();
                if (N <= 0) {
                    System.out.println("Lỗi: N phải là một số nguyên dương. Vui lòng nhập lại.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên.");
                scanner.next();
            }
        }

        // Bước 2: Nhập N số nguyên và tính tổng
        System.out.println("Vui lòng nhập " + N + " số nguyên:");
        for (int i = 1; i <= N; i++) {
            while (true) {
                System.out.print("Nhập số thứ " + i + ": ");
                try {
                    int so = scanner.nextInt();
                    tong += so; // Cộng dồn vào tổng
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên.");
                    scanner.next();
                }
            }
        }

        // Bước 3: In ra tổng
        System.out.println("Tổng của " + N + " số nguyên đã nhập là: " + tong);

        scanner.close();
    }
}
