import java.util.Scanner;

public class Task {
    public static void main(String[] args) {
        
        Scanner ns = new Scanner(System.in);
        int nilaiMtk;
        int nilaiInggris;
        int fisika;

        System.out.println("Masukkan nilai Matematika: ");
        nilaiMtk = ns.nextInt();

        System.out.println("Masukkan nilai Bahasa Inggris: ");
        nilaiInggris = ns.nextInt();

        System.out.println("Masukkan nilai Fisika: ");
        fisika = ns.nextInt();

        if (nilaiMtk == 75 && nilaiInggris != 75) {
            System.out.println("lulus");
        } else {
            System.out.println("tidak lulus");
        }

        if (nilaiInggris > 90 || fisika < 75) {
            System.out.println("anda pintar");
        } else {
            System.out.println("harus belajar lebih giat");
        }

        ns.close();
    }
}