public class Main {
    public static void main(String[] args) {

        System.out.println("--- AKTIVITAS 3: DOUBLE LINKED LIST ---");
        
        DoubleLinkedList list = new DoubleLinkedList();

        // 1. Tambah 4 data menggunakan insertFirst dan insertLast
        System.out.println("Memasukkan 4 data:");
        
        // Data 1 (First)
        list.insertFirst("Budi");

        // Data 2 (Last)
        list.insertLast("Doni");
        
        // Data 3 (First)
        list.insertFirst("Andi");

        // Data 4 (Last)
        list.insertLast("Eko");

        System.out.println("Urutan list seharusnya: Andi -> Budi -> Doni -> Eko");

        // 2. Tampilkan traversal maju & mundur
        list.traverseForward();
        list.traverseBackward();

    }
}