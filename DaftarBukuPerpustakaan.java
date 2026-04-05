import java.util.LinkedList;
import java.util.Scanner;

class Buku {
    String kode;
    String judul;
    String penulis;

    public Buku(String kode, String judul, String penulis) {
        this.kode = kode;
        this.judul = judul;
        this.penulis = penulis;
    }

    @Override
    public String toString() {
        return "Kode: " + kode + ", Judul: " + judul + ", Penulis: " + penulis;
    }
}

public class DaftarBukuPerpustakaan {
    static LinkedList<Buku> daftarBuku = new LinkedList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n===== MENU PERPUSTAKAAN =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku Berdasarkan Judul");
            System.out.println("4. Update Data Buku");
            System.out.println("5. Tampilkan Semua Buku");
            System.out.println("6. Hitung Total Buku");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); 

            switch (pilihan) {
                case 1:
                    tambahBuku();
                    break;
                case 2:
                    hapusBuku();
                    break;
                case 3:
                    cariBuku();
                    break;
                case 4:
                    updateBuku();
                    break;
                case 5:
                    tampilkanSemuaBuku();
                    break;
                case 6:
                    hitungTotalBuku();
                    break;
                case 0:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }

    // a. Tambah buku
    public static void tambahBuku() {
        System.out.print("Masukkan kode buku: ");
        String kode = input.nextLine();
        System.out.print("Masukkan judul buku: ");
        String judul = input.nextLine();
        System.out.print("Masukkan penulis buku: ");
        String penulis = input.nextLine();

        daftarBuku.add(new Buku(kode, judul, penulis));
        System.out.println("Buku berhasil ditambahkan!");
    }

    // b. Hapus buku
    public static void hapusBuku() {
        System.out.print("Masukkan kode buku yang ingin dihapus: ");
        String kode = input.nextLine();

        for (Buku b : daftarBuku) {
            if (b.kode.equals(kode)) {
                daftarBuku.remove(b);
                System.out.println("Buku berhasil dihapus!");
                return;
            }
        }
        System.out.println("Buku tidak ditemukan!");
    }

    // c. Cari buku berdasarkan judul
    public static void cariBuku() {
        System.out.print("Masukkan judul buku: ");
        String judul = input.nextLine();

        for (Buku b : daftarBuku) {
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.println("Buku ditemukan:");
                System.out.println(b);
                return;
            }
        }
        System.out.println("Buku tidak ditemukan!");
    }

    // d. Update data buku
    public static void updateBuku() {
        System.out.print("Masukkan kode buku yang ingin di-update: ");
        String kode = input.nextLine();

        for (Buku b : daftarBuku) {
            if (b.kode.equals(kode)) {
                System.out.print("Masukkan judul baru: ");
                b.judul = input.nextLine();
                System.out.print("Masukkan penulis baru: ");
                b.penulis = input.nextLine();
                System.out.println("Data buku berhasil di-update!");
                return;
            }
        }
        System.out.println("Buku tidak ditemukan!");
    }

    // e. Tampilkan seluruh buku
    public static void tampilkanSemuaBuku() {
        if (daftarBuku.isEmpty()) {
            System.out.println("Tidak ada buku dalam daftar.");
            return;
        }
        System.out.println("\n=== Daftar Buku ===");
        for (Buku b : daftarBuku) {
            System.out.println(b);
        }
    }

    // f. Hitung total buku
    public static void hitungTotalBuku() {
        System.out.println("Total buku: " + daftarBuku.size());
    }
}
