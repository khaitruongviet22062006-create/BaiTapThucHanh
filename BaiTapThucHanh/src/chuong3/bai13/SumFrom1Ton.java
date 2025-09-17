package chuong3.bai13;

public class SumFrom1Ton {
	 public static void main(String[] args) {
	        if (args.length == 0) {
	            System.out.println("Vui lòng truyền vào một số nguyên n qua command line.");
	            return;
	        }

	        int n = Integer.parseInt(args[0]);
	        int sum = 0;

	        for (int i = 1; i <= n; i++) {
	            sum += i;
	        }

	        System.out.println("Tổng từ 1 đến " + n + " là: " + sum);
	    }

}
