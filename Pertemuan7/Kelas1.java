package praktikum7;

class Kucing {
    String nama;
    int umur;

    void bersuara() {
        System.out.println(nama + " (umur " + umur + " tahun) mengeong: Meong!");
    }
}

public class Kelas1 {
    public static void main(String[] args) {

        Kucing kucing1 = new Kucing();

        kucing1.nama = "Mochi";
        kucing1.umur = 2;

        kucing1.bersuara();
    }
}
