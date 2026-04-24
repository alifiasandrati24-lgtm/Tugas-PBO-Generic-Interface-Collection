public class MahasiswaKu {
    public static void main(String[] args) {

        Mahasiswa<String, Integer> m = new Mahasiswa<>();

        m.setNim("102020");
        m.setName("Ferdi");
        m.setKelas(2);

        System.out.println(m.getNim());
        System.out.println(m.getName());
        System.out.println(m.getKelas());
    }
}
