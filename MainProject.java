import java.util.ArrayList;

public class MainProject {
    public static void main(String[] args) {

        ArrayList<LaptopBase> daftar = new ArrayList<>();

        daftar.add(new LaptopBase("Lenovo"));
        daftar.add(new Asus());

        for (LaptopBase l : daftar) {
            l.nyala();
        }
    }
}
