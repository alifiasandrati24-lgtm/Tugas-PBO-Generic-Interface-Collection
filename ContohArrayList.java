import java.util.ArrayList;

public class ContohArrayList {
    public static void main(String[] args) {

        ArrayList<String> nama = new ArrayList<>();

        nama.add("Alifia");
        nama.add("Sandra");
        nama.add("Dimas");

        for (String n : nama) {
            System.out.println(n);
        }
    }
}
