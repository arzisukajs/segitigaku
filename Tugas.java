// Siti ingin membeli blender baru di sebuah toko elektronik.
// Toko tersebut aturan diskon seperti berikut:

// jika siti adalah member dan total belanja nya di atas 500.000, maka ia 
// mendapat diskon 10%

// jika siti bukan member, tetapi total belanja nya lebih dari 1000.000, maka ia
// mendapat diskon 5%

// program harus meminta harga blender dan status keanggotaan (member / non member)
// lalu menghitung total harga setelah diskon dan menapilkannya ke layar

import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double hargaBlender;
        String statusKeanggotaan;
        double totalHarga;

        System.out.print("Masukkan harga blender: ");
        hargaBlender = input.nextDouble();

        totalHarga = hargaBlender;

        System.out.print("Apakah Anda member? (ya/tidak): ");
        statusKeanggotaan = input.nextLine();

        if(statusKeanggotaan.equals("ya") && hargaBlender > 500000) {
            totalHarga = hargaBlender * 0.9; //0,9 dapet dari 100%-10%
        } else if(statusKeanggotaan.equals("tidak") && hargaBlender > 1000000) {
            totalHarga = hargaBlender * 0.95; // 0,95 dapet dari 100%-5%
        }

        System.out.println("Total harga setelah diskon: " + totalHarga);

        input.close();
    }
}