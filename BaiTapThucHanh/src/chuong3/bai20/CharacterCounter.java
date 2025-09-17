package chuong3.bai20;

import java.util.Scanner;

public class CharacterCounter {

    
    public static int demKyTuSo(String inputString) {
        int soLuong = 0;
        // Duyệt qua từng ký tự trong chuỗi
        for (int i = 0; i < inputString.length(); i++) {
            char kyTu = inputString.charAt(i);
            // Kiểm tra xem ký tự đó có phải là số hay không
            if (Character.isDigit(kyTu)) {
                soLuong++;
            }
        }
        return soLuong;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào một chuỗi: ");
        String s = scanner.nextLine();
        scanner.close();

        int soKyTuSo = demKyTuSo(s);
        System.out.println("Số lượng ký tự là số trong chuỗi là: " + soKyTuSo);
    }
}

