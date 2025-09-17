package chuong3.bai21;

public class TachChuoi {
	public static void main(String[] args) {
        String chuoiGoc = "Bai Tap Mon Lap Trinh Java";

        String[] mangCacTu = chuoiGoc.split("\\s+");

        for (String tu : mangCacTu) {
            System.out.println(tu);
        }
    }
}
