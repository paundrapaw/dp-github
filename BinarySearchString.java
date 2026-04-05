public class BinarySearchString {
    public static void main(String[] args) {
        String[] nama = {"Andi", "Budi", "Citra", "Dewi", "Eka"};
        String cari = "Citra";

        int low = 0;
        int high = nama.length - 1;
        int mid;

        while (low <= high) {
            mid = (low + high) / 2;
            int hasil = nama[mid].compareToIgnoreCase(cari);

            if (hasil == 0) {
                System.out.println("Nama ditemukan pada indeks: " + mid);
                break;
            } else if (hasil < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
    }
}