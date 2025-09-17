package chuong3.bai19;
import java.util.Scanner;
public class CountA {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi bất kỳ: ");
        String chuoi = scanner.nextLine();

        int dem = 0;

        for (int i = 0; i < chuoi.length(); i++) {
            char kyTu = chuoi.charAt(i);
            if (kyTu == 'a') {
                dem++;
            }
        }

        System.out.println("Số lần xuất hiện của ký tự 'a' trong chuỗi là: " + dem);
        
        scanner.close();
    }
}
