package chuong3.bai23;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TimUSCLN {

    public static int timUSCLN(int a, int b) {
        a = Math.abs(a); // Đảm bảo làm việc với số dương
        b = Math.abs(b); // USCLN của 2 số âm cũng giống như 2 số dương

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soThuNhat;
        int soThuHai;

        while (true) {
            System.out.print("Nhập số nguyên thứ nhất: ");
            try {
                soThuNhat = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên.");
                scanner.next();
            }
        }

        while (true) {
            System.out.print("Nhập số nguyên thứ hai: ");
            try {
                soThuHai = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên.");
                scanner.next();
            }
        }

        System.out.println("USCLN của " + soThuNhat + " và " + soThuHai + " là: " + timUSCLN(soThuNhat, soThuHai));

        scanner.close();
    }
}
