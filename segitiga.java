/* import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan alas segitiga: ");
        double alas = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        double luas = 0.5 * alas * tinggi;
        double keliling = 3 * alas;

        System.out.println("\nLuas segitiga: " + luas);
        System.out.println("Keliling segitiga: " + keliling);

        input.close();
    }
} */

import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner albani = new Scanner(System.in);

        double luas;
        double keliling;
        double alas;
        double tinggi;
        double sisi;

        System.out.print("Masukkan alas segitiga: ");
        alas = albani.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = albani.nextDouble();
        
        System.out.print("Masukkan sisi segitiga: ");
        sisi = albani.nextDouble();

        luas = 0.5 * alas * tinggi;
        keliling = sisi * alas;

        System.out.println("Luas segitiga: " + luas);
        System.out.println("Keliling segitiga: " + keliling);
    }
}