public class SelectionSortAscending {

    public static void main(String[] args) {

        int[] data = {25, 10, 14, 56, 89, 75, 34};

        System.out.println("Data sebelum sorting:");
        for (int d : data) System.out.print(d + " ");

        selectionSortAsc(data);

        System.out.println("\n\nData setelah sorting ascending:");
        for (int d : data) System.out.print(d + " ");
    }


    public static void selectionSortAsc(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {

            int minIndex = i;   

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}
