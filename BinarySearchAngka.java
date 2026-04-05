public class BinarySearchAngka {
    public static void main(String[] args) {
        int[] data = {5, 7, 23, 32, 34, 62};
        int cari = 23;

        int low = 0;
        int high = data.length - 1;
        int mid;
        boolean ditemukan = false;

        while (low <= high) {
            mid = (low + high) / 2;

            if (data[mid] == cari) {
                System.out.println("Data ditemukan pada indeks: " + mid);
                ditemukan = true;
                break;
            } else if (data[mid] < cari) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (!ditemukan) {
            System.out.println("Data tidak ditemukan");
        }
    }
}