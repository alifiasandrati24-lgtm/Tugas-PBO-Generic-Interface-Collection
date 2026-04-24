class Mahasiswa<T, U> {

    private T nim;
    private T name;
    private U kelas;

    public void setNim(T nim) {
        this.nim = nim;
    }

    public void setName(T name) {
        this.name = name;
    }

    public void setKelas(U kelas) {
        this.kelas = kelas;
    }

    public T getNim() {
        return nim;
    }

    public T getName() {
        return name;
    }

    public U getKelas() {
        return kelas;
    }
}
