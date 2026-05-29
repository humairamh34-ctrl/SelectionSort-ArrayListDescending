import java.util.ArrayList;
import java.util.Scanner;

public class SelectionSortArrayListDescending {

    // Method dengan parameter ArrayList untuk sorting secara descending
    public static void selectionSortDescending(ArrayList<Integer> list) {
        int n = list.size();

        // Proses Selection Sort dari Kiri ke Kanan (Mencari Nilai Terbesar)
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i; // Asumsi nilai terbesar ada di indeks ke-i

            // Cari nilai maksimal di sisa ArrayList sebelah kanan
            for (int j = i + 1; j < n; j++) {
                if (list.get(j) > list.get(maxIdx)) {
                    maxIdx = j; // Update indeks jika ditemukan nilai yang lebih besar
                }
            }

            // Proses penukaran nilai menggunakan fungsi get() dan set() milik ArrayList
            int temp = list.get(maxIdx);
            list.set(maxIdx, list.get(i));
            list.set(i, temp);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Inisialisasi ArrayList untuk menampung data dinamis
        ArrayList<Integer> data = new ArrayList<>();

        // Input jumlah data oleh user
        System.out.print("Masukkan jumlah data: ");
        int jumlahData = input.nextInt();

        // Input setiap elemen ke dalam ArrayList
        System.out.println("Masukkan nilainya satu per satu:");
        for (int i = 0; i < jumlahData; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            int nilai = input.nextInt();
            data.add(nilai); // Menambahkan data ke dalam ArrayList
        }

        // Tampilkan data sebelum diurutkan
        System.out.println("\nData sebelum diurutkan: " + data);

        // Memanggil fungsi sorting dengan argumen ArrayList
        selectionSortDescending(data);

        // Tampilkan hasil akhir setelah diurutkan secara descending
        System.out.println("Deret data setelah diurutkan (Descending): " + data);

        input.close();
    }
}
