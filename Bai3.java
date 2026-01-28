import java.util.ArrayList;
import java.util.List;

public class Bai3 {

    public static void main(String[] args) {
        List<String> giaoDich = new ArrayList<>();

        for (int i = 1; i <= 10000; i++) {
            giaoDich.add("MS" + i + " - 2026-01-28");
        }

        long startPlus = System.currentTimeMillis();
        String baoCaoPlus = "Thời gian hệ thống: " + System.currentTimeMillis() + "\n";
        for (String gd : giaoDich) {
            baoCaoPlus += gd + "\n";
        }
        long endPlus = System.currentTimeMillis();

        long startBuilder = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("Thời gian hệ thống: ").append(System.currentTimeMillis()).append("\n");
        for (String gd : giaoDich) {
            sb.append(gd).append("\n");
        }
        String baoCaoBuilder = sb.toString();
        long endBuilder = System.currentTimeMillis();

        System.out.println("Thời gian dùng String (+): " + (endPlus - startPlus) + " ms");
        System.out.println("Thời gian dùng StringBuilder: " + (endBuilder - startBuilder) + " ms");
    }
}
