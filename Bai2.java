import java.util.Scanner;

public class Bai2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String moTa = sc.nextLine();

        if (moTa.contains("Kệ:")) {
            int start = moTa.indexOf("Kệ:") + 3;
            int end = moTa.indexOf(",", start);

            if (end == -1) {
                end = moTa.length();
            }

            String maViTri = moTa.substring(start, end).trim();
            String moTaMoi = moTa.replace("Kệ:", "Vị trí lưu trữ:");

            System.out.println(maViTri);
            System.out.println(moTaMoi);
        }

        sc.close();
    }
}
