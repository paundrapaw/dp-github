import java.util.ArrayList;
import java.util.Scanner;

public class perpustakaandigital {

    // ================= CLASS BUKU =================
    static class Buku {
        String judul;
        String penulis;
        int stok;

        Buku(String judul, String penulis, int stok) {
            this.judul = judul;
            this.penulis = penulis;
            this.stok = stok;
        }

        void tampilkanInfo() {
            System.out.println("Judul   : " + judul);
            System.out.println("Penulis : " + penulis);
            System.out.println("Stok    : " + stok);
            System.out.println("----------------------");
        }
    }

    // ================= CLASS PERPUSTAKAAN =================
    static class Perpustakaan {
        ArrayList<Buku> daftarBuku = new ArrayList<>();

        void tambahBuku(Buku buku) {
            daftarBuku.add(buku);
            System.out.println("Buku berhasil ditambahkan!");
        }

        void tampilkanBuku() {
            if (daftarBuku.isEmpty()) {
                System.out.println("Belum ada buku di perpustakaan.");
            } else {
                System.out.println("\n=== DAFTAR BUKU ===");
                for (Buku b : daftarBuku) {
                    b.tampilkanInfo();
                }
            }
        }

        void pinjamBuku(String judul) {
            for (Buku b : daftarBuku) {
                if (b.judul.equalsIgnoreCase(judul)) {
                    if (b.stok > 0) {
                        b.stok--;
                        System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
                    } else {
                        System.out.println("Stok buku habis!");
                    }
                    return;
                }
            }
            System.out.println("Buku tidak ditemukan.");
        }

        void kembalikanBuku(String judul) {
            for (Buku b : daftarBuku) {
                if (b.judul.equalsIgnoreCase(judul)) {
                    b.stok++;
                    System.out.println("Buku \"" + judul + "\" berhasil dikembalikan.");
                    return;
                }
            }
            System.out.println("Buku tidak ditemukan.");
        }
    }

    // ================= MAIN PROGRAM =================
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();
        int pilihan;

        do {
            System.out.println("\n=== PERPUSTAKAAN DIGITAL ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Judul Buku   : ");
                    String judul = input.nextLine();
                    System.out.print("Penulis      : ");
                    String penulis = input.nextLine();
                    System.out.print("Jumlah Stok  : ");
                    int stok = input.nextInt();
                    perpustakaan.tambahBuku(new Buku(judul, penulis, stok));
                    break;

                case 2:
                    perpustakaan.tampilkanBuku();
                    break;

                case 3:
                    System.out.print("Judul buku yang dipinjam: ");
                    String pinjam = input.nextLine();
                    perpustakaan.pinjamBuku(pinjam);
                    break;

                case 4:
                    System.out.print("Judul buku yang dikembalikan: ");
                    String kembali = input.nextLine();
                    perpustakaan.kembalikanBuku(kembali);
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan Perpustakaan Digital.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);

        input.close();
    }
}
