package chuong3.bai15;

public class MaxMin {
	public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Vui lòng nhập ít nhất một số nguyên qua command line.");
            return;
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (String arg : args) {
            int number = Integer.parseInt(arg);

            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }
        }

        System.out.println("Số lớn nhất là: " + max);
        System.out.println("Số nhỏ nhất là: " + min);
    }
}
