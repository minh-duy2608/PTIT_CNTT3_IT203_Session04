import java.util.Scanner;

public class Bai1 {

    public static String chuanHoaTenTacGia(String input) {
        input = input.trim().replaceAll("\\s+", " ").toLowerCase();

        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            result.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1))
                    .append(" ");
        }

        return result.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String tenSach = sc.nextLine();
        String tacGia = sc.nextLine();
        String theLoai = sc.nextLine();

        tenSach = tenSach.trim()
                .replaceAll("\\s+", " ")
                .toUpperCase();

        tacGia = chuanHoaTenTacGia(tacGia);

        System.out.println(tenSach + " - Tác giả: " + tacGia);

        sc.close();
    }
}
