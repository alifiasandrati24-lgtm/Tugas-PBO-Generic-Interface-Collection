class LaptopBase implements Perangkat {

    private String merk;

    public LaptopBase(String merk) {
        this.merk = merk;
    }

    public String getMerk() {
        return merk;
    }

    public void nyala() {
        System.out.println(merk + " menyala");
    }

    public void mati() {
        System.out.println(merk + " mati");
    }
}
