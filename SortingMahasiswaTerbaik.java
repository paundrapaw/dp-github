import java.util.Scanner;

public class SortingMahasiswaTerbaik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input jumlah mahasiswa: ");
        int n = input.nextInt();
        input.nextLine(); 

        String[] nama = new String[n];
        int[] nilai = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            System.out.print("Nama  : ");
            nama[i] = input.nextLine();
            System.out.print("Nilai : ");
            nilai[i] = input.nextInt();
            input.nextLine(); 
        }

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (nilai[j] > nilai[maxIndex]) { 
                    maxIndex = j;
                }
            }

            int tempNilai = nilai[i];
            nilai[i] = nilai[maxIndex];
            nilai[maxIndex] = tempNilai;

            String tempNama = nama[i];
            nama[i] = nama[maxIndex];
            nama[maxIndex] = tempNama;
        }

        System.out.println("\n=== RANKING NILAI MAHASISWA (DESCENDING) ===");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " - " + nilai[i]);
        }

        double total = 0;
        for (int i = 0; i < n; i++) {
            total += nilai[i];
        }
        double rata = total / n;
        System.out.println("\nRata-rata nilai: " + rata);

        System.out.println("\n=== 3 Mahasiswa Terbaik ===");
        int batas = Math.min(3, n);
        for (int i = 0; i < batas; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " - " + nilai[i]);
        }
    }
}
