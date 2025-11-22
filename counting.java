public class counting {
    public static void countingSort(int[] arr) {
        int max = arr[0];

        // Cari nilai maksimum
        for (int i = 1; i < arr.length; i++)
            if (arr[i] > max) max = arr[i];

        int[] count = new int[max + 1];

        // Hitung frekuensi setiap angka
        for (int num : arr)
            count[num]++;

        int index = 0;

        // Susun kembali dari terbesar ke terkecil
        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {7, 12, 4, 9, 15, 3, 10, 8};

        countingSort(data);

        System.out.println("Hasil (Descending):");
        for (int d : data) System.out.print(d + " ");
    }
}
