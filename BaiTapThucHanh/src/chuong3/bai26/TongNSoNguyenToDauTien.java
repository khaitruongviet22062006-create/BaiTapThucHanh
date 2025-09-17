package chuong3.bai26;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TongNSoNguyenToDauTien {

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
        long tongNSoNguyenTo = 0; // Sử dụng long để chứa tổng có thể lớn
        int demSoNguyenTo = 0; // Biến đếm số lượng số nguyên tố đã tìm thấy
        int currentNum = 2;   // Bắt đầu kiểm tra từ số 2

        // Nhập N từ người dùng và kiểm tra tính hợp lệ
        while (true) {
            System.out.print("Nhập N (số lượng số nguyên tố đầu tiên muốn tính tổng): ");
            try {
                N = scanner.nextInt();
                if (N <= 0) {
                    System.out.println("Lỗi: N phải là một số nguyên dương. Vui lòng nhập lại.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên dương.");
                scanner.next();
            }
        }

        // Vòng lặp để tìm N số nguyên tố đầu tiên
        while (demSoNguyenTo < N) {
            if (isPrime(currentNum)) {
                tongNSoNguyenTo += currentNum;
                demSoNguyenTo++;
            }
            currentNum++; // Tăng số cần kiểm tra lên 1
        }

        System.out.println("Tổng của " + N + " số nguyên tố đầu tiên là: " + tongNSoNguyenTo);

        scanner.close();
    }
}