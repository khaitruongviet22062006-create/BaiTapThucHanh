package chuong3.bai14;

public class TongLeHoacChan {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Vui lòng truyền vào số nguyên n qua command line.");
            return;
        }

        int n = Integer.parseInt(args[0]);
        int sum = 0;

        if (n % 2 == 0) {
            // n là số chẵn → cộng các số chẵn từ 2 đến n
            for (int i = 2; i <= n; i += 2) {
                sum += i;
            }
            System.out.println("Tổng các số chẵn từ 2 đến " + n + " là: " + sum);
        } else {
            // n là số lẻ → cộng các số lẻ từ 1 đến n
            for (int i = 1; i <= n; i += 2) {
                sum += i;
            }
            System.out.println("Tổng các số lẻ từ 1 đến " + n + " là: " + sum);
        }
    }
}
