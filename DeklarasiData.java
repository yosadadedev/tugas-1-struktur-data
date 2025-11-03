import java.util.LinkedList;

public class DeklarasiData {
    public static void main(String[] args) {
        // 1. Deklarasi variabel integer bernama StrukturBaris
        int StrukturBaris = 9;
        System.out.println("Struktur Baris: " + StrukturBaris);
        // 2. Deklarasi variabel string bernama KataBaru
        String KataBaru = "Deklarasi tipe data string";
        System.out.println("Kata Baru: " + KataBaru);
        // 3. Deklarasi array satu dimensi dengan nama empatAngka
        int[] empatAngka = {7, 10, 20, 23};
        for (int i = 0; i < empatAngka.length; i++) {
            System.out.println("Angka ke-" + i + " adalah: " + empatAngka[i]); // Menampilkan setiap elemen array empatAngka
        }
        System.out.println("Jumlah elemen array empatAngka adalah: " + empatAngka);
        // 4. Deklarasi array dua dimensi dengan nama Angka
        String[][] Angka = {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };
        for (int i = 0; i < Angka.length; i++) {
            for (int j = 0; j < Angka[i].length; j++) {
                System.out.println("Elemen baris " + i + " kolom " + j + " adalah: " + Angka[i][j]); // menampilkan type nilai dalam bentuk string
            }
        }
        System.out.println("Jumlah elemen array dua dimensi Angka adalah: " + Angka);
        // 5. Deklarasi Linked List dengan nama listAngka
        LinkedList<Integer> listAngka = new LinkedList<>();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);
        System.out.println("Linked List listAngka: " + listAngka);
    }
}
