import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bai4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String maThe = sc.nextLine();

        if (!maThe.matches("^[A-Z]{2}.*")) {
            System.out.println("Thiếu hoặc sai tiền tố chữ cái in hoa");
        } else if (!maThe.matches("^[A-Z]{2}\\d{4}.*")) {
            System.out.println("Năm không hợp lệ");
        } else if (!maThe.matches("^[A-Z]{2}\\d{4}\\d{5}$")) {
            System.out.println("Thiếu hoặc sai 5 chữ số cuối");
        } else {
            Pattern pattern = Pattern.compile("^[A-Z]{2}\\d{4}\\d{5}$");
            Matcher matcher = pattern.matcher(maThe);

            if (matcher.matches()) {
                System.out.println("Mã thẻ hợp lệ");
            }
        }

        sc.close();
    }
}
