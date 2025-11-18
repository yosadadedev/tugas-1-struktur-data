import java.util.LinkedList;

public class DeklarasiData {
    public static void main(String[] args) {
        // 1. Deklarasi variabel integer bernama StrukturBaris
        int StrukturBaris = 10;
        System.out.println(StrukturBaris);



        // 2. Deklarasi variabel string bernama KataBaru
        String KataBaru = "Deklarasi tipe data String";
        System.out.println(KataBaru);




        // 3. Deklarasi array satu dimensi dengan nama empatAngka
        int[] empatAngka = {7, 10, 20, 23};
        for(int angka : empatAngka) {
            System.out.println(angka + " ");
        }
        System.out.println();




        // 4. Deklarasi array dua dimensi dengan nama Angka
        String[][] Angka =  {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };
        for (int i = 0; i < Angka.length; i++) { // Loop baris
            for (int j = 0; j < Angka[i].length; j++) { // Loop kolom
                System.out.print(Angka[i][j] + "\t"); // Menampilkan tiap nilai dalam bentuk tabel
            }
            System.out.println();
        }

        

        // 5. Deklarasi Linked List dengan nama listAngka
        LinkedList<Integer> listAngka = new  LinkedList<>();

        // Menambahkan elemen ke dalam linked list
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);

        // menampilkan isis linked list
        System.out.println("Isi Linked List" + listAngka);

    }
}
