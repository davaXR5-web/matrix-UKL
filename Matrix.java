import java.util.Scanner;

public class Matrix{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("penjumlahan matrix");
        System.out.print("Masukkan jumlah baris (m): ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom (n): ");
        int kolom = input.nextInt();
        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasilMatriks = new int[baris][kolom];
        System.out.println("\n--- Masukkan Elemen Matriks A (" + baris + "x" + kolom + ") ---");
        masukkanElemenMatriks(input, matriksA, baris, kolom, "A");
        System.out.println("\n--- Masukkan Elemen Matriks B (" + baris + "x" + kolom + ") ---");
        masukkanElemenMatriks(input, matriksB, baris, kolom, "B");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasilMatriks[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }
        System.out.println("Matriks A:");
        cetakMatriks(matriksA, baris, kolom);
        System.out.println("\nMatriks B:");
        cetakMatriks(matriksB, baris, kolom);
        System.out.println("\n--- Hasil Penjumlahan (Matriks A + B) ---");
        cetakMatriks(hasilMatriks, baris, kolom);
        input.close();
    }
    public static void masukkanElemenMatriks(Scanner input, int[][] matriks, int baris, int kolom, String nama) {
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(nama + "[" + (i + 1) + "][" + (j + 1) + "] = ");
                matriks[i][j] = input.nextInt();
            }
        }
    }
    public static void cetakMatriks(int[][] matriks, int baris, int kolom) {
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("%4d", matriks[i][j]); 
            }
            System.out.println();
        }
    }
}