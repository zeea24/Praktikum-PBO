package praktikum7;

class Civitas {
    String nama;
    String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampilkanInfo() {
        System.out.println("Fakultas Teknik | Nama: " + nama + " | Status: " + status);
    }
}

class Dosen extends Civitas {
    String nidn;

    Dosen(String nama, String nidn) {
        super(nama, "Dosen");
        this.nidn = nidn;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  NIDN: " + nidn);
    }
}

class Mahasiswa extends Civitas {
    String npm;

    Mahasiswa(String nama, String npm) {
        super(nama, "Mahasiswa");
        this.npm = npm;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  NPM : " + npm);
    }
}

class Staff extends Civitas {
    String nip;

    Staff(String nama, String nip) {
        super(nama, "Staff");
        this.nip = nip;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  NIP : " + nip);
    }
}

public class Latihan6 {
    public static void main(String[] args) {
        Civitas d1 = new Dosen("Ir. Budi Santoso, M.T.", "0412088001");
        Civitas m1 = new Mahasiswa("Zee Dineschara", "5520125086");
        Civitas s1 = new Staff("Dedi Kurniawan", "198505102010011002");

        d1.tampilkanInfo();
        m1.tampilkanInfo();
        s1.tampilkanInfo();
    }
}