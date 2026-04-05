import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 Contoh program: Sorting data campuran (NIM, Nama, Nilai)
 - Menyimpan 5 data
 - Menampilkan sebelum & sesudah sorting
 - Sorting by nilai (desc) dan sorting by nama (asc)
*/
public class SortingChallenge {

    public static void main(String[] args) {

        // Data campuran (NIM, Nama, Nilai)
        List<Student> students = new ArrayList<>();
        students.add(new Student("239540001", "Muhammad Nabil", 78));
        students.add(new Student("239540002", "Salwa Fitriani", 85));
        students.add(new Student("239540003", "Paundra Pratama", 85)); // sama nilai dgn Salwa -> nama tiebreaker
        students.add(new Student("239540004", "Lamada Handika", 89));
        students.add(new Student("239540005", "Defa Dianah", 92));

        System.out.println("=== Data Awal ===");
        printList(students);

        // a) Sort by Nilai: tertinggi -> terendah (descending)
        List<Student> byNilaiDesc = new ArrayList<>(students); // salinan agar data asli tetap
        byNilaiDesc.sort(
            Comparator.comparingInt(Student::getNilai).reversed()
                      .thenComparing(Student::getNama, String.CASE_INSENSITIVE_ORDER)
        );

        System.out.println("\n=== Sorted: Nilai (Tertinggi -> Terendah) ===");
        printList(byNilaiDesc);

        // b) Sort by Nama: ascending (A -> Z)
        List<Student> byNamaAsc = new ArrayList<>(students); // salinan lain
        byNamaAsc.sort(Comparator.comparing(Student::getNama, String.CASE_INSENSITIVE_ORDER));

        System.out.println("\n=== Sorted: Nama (Ascending) ===");
        printList(byNamaAsc);
    }

    private static void printList(List<Student> list) {
        System.out.printf("%-8s | %-15s | %s%n", "NIM", "Nama", "Nilai");
        System.out.println("----------------------------------------");
        for (Student s : list) {
            System.out.printf("%-8s | %-15s | %d%n", s.getNim(), s.getNama(), s.getNilai());
        }
    }

    // Kelas data sederhana
    static class Student {
        private String nim;
        private String nama;
        private int nilai;

        public Student(String nim, String nama, int nilai) {
            this.nim = nim;
            this.nama = nama;
            this.nilai = nilai;
        }

        public String getNim() { return nim; }
        public String getNama() { return nama; }
        public int getNilai() { return nilai; }

        @Override
        public String toString() {
            return nim + " | " + nama + " | " + nilai;
        }
    }
}
