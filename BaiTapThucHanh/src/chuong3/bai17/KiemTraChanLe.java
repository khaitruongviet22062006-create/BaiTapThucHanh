package chuong3.bai17;

import java.util.Scanner;

public class KiemTraChanLe {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Nhập một số nguyên: ");
			int n = scanner.nextInt();

			if (n == 0) {
			    System.out.println("Số không");
			} else if (n % 2 == 0) {
			    System.out.println("Số chẵn");
			} else {
			    System.out.println("Số lẻ");
			}
		}
    }
}



