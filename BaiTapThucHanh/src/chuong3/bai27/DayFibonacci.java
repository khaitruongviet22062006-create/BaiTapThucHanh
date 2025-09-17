package chuong3.bai27;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DayFibonacci {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;

        while (true) {
            System.out.print("Nhập số nguyên dương n (số lượng phần tử Fibonacci): ");
            try {
                n = scanner.nextInt();
                if (n <= 0) {
                    System.out.println("Lỗi: n phải là một số nguyên dương. Vui lòng nhập lại.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Đầu vào không hợp lệ. Vui lòng nhập một số nguyên dương.");
                scanner.next();
            }
        }

        System.out.println(n + " số đầu tiên của chuỗi Fibonacci (bắt đầu bằng 1, 1) là:");

        if (n == 1) {
            System.out.print("1");
        } else if (n == 2) {
            System.out.print("1, 1");
        } else {
            long a = 1;
            long b = 1;
            System.out.print(a + ", " + b);

            for (int i = 3; i <= n; i++) {
                long nextFib = a + b;
                System.out.print(", " + nextFib);
                a = b;
                b = nextFib;
            }
        }
        System.out.println();

        scanner.close();
    }
}
