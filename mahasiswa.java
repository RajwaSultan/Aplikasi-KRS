import java.util.ArrayList;

public class mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> listMK;

    public mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        listMK = new ArrayList<>();
    }

    public void tambahMataKuliah(MataKuliah mk) {
        listMK.add(mk);
    }

    public int getTotalSKS() {
        int total = 0;
        for (MataKuliah mk : listMK) {
            total += mk.ambilsks();
        }
        return total;
    }

    public void cetakKRS() {
        System.out.println("\n=======================================");
        System.out.println("           KARTU RENCANA STUDI");
        System.out.println("=======================================");
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);

        System.out.println("\nDaftar Mata Kuliah:");
        System.out.println("----------------------------------------------");
        System.out.println("|  Kode    | Nama Mata Kuliah         | SKS |");
        System.out.println("----------------------------------------------");

        for (MataKuliah mk : listMK) {
            System.out.printf("| %-8s | %-25s | %-3d |\n",
                    mk.ambilkode(),
                    mk.ambilnama(),
                    mk.ambilsks());
        }

        System.out.println("----------------------------------------------");
        System.out.println("Total SKS : " + getTotalSKS());

        System.out.println("\nTTD KPS : " + nama + " (" + nim + ")");
        System.out.println("=======================================");
    }
}
