public class merge {
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;   // Jika elemen kurang dari 2, tidak perlu sorting

        int mid = arr.length / 2;
        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        // Pisah array kiri
        for (int i = 0; i < mid; i++)
            left[i] = arr[i];

        // Pisah array kanan
        for (int i = mid; i < arr.length; i++)
            right[i - mid] = arr[i];

        mergeSort(left);   // Sorting bagian kiri
        mergeSort(right);  // Sorting bagian kanan

        merge(arr, left, right);  // Gabungkan kembali (descending)
    }

    public static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        // Gabung dari besar ke kecil
        while (i < left.length && j < right.length) {
            if (left[i] >= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        // Masukkan sisa elemen jika ada
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    public static void main(String[] args) {
        int[] data = {35, 12, 67, 23, 89, 54, 41, 10};

        mergeSort(data);

        System.out.println("Hasil (Descending):");
        for (int d : data) System.out.print(d + " ");
    }
}
