import java.util.Scanner;

public class KRS {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Input Data Mahasiswa ===");
        System.out.print("Masukkan NIM  : ");
        String nim = sc.nextLine();

        System.out.print("Masukkan Nama : ");
        String nama = sc.nextLine();

        mahasiswa mhs = new mahasiswa(nim, nama);

        System.out.println("\n=== Input Mata Kuliah ===");

        while (true) {
            if (mhs.getTotalSKS() >= 24) {
                System.out.println("\n!! SKS sudah mencapai batas 24 !!");
                break;
            }

            System.out.print("\nKode MK          : ");
            String kode = sc.nextLine();

            System.out.print("Nama Mata Kuliah : ");
            String nm = sc.nextLine();

            System.out.print("SKS              : ");
            int sks = sc.nextInt();
            sc.nextLine(); 

            if (mhs.getTotalSKS() + sks > 24) {
                System.out.println("SKS melebihi batas! Mata kuliah tidak ditambahkan.");
                continue;
            }

            mhs.tambahMataKuliah(new MataKuliah(kode, nm, sks));
            System.out.println("Mata kuliah berhasil ditambahkan.");

            System.out.print("Tambah lagi? (y/n): ");
            String lanjut = sc.nextLine();

            if (!lanjut.equalsIgnoreCase("y")) break;
        }

       
        mhs.cetakKRS();

        sc.close();
    }
}
