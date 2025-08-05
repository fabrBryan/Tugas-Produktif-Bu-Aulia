
import java.util.Scanner;

public class belanjaBarangBryann {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("masukkan nama barang: ");
        String namabarang1 = input.nextLine();
        System.out.println("masukkan harga barang: ");
        double hargabarang1 = input.nextDouble();
        input.nextLine(); // Clear the newline character from the buffer
        System.out.println("masukkan nama barang: ");
        String namabarang2 = input.nextLine();
        System.out.println("masukkan harga barang: ");
        double hargabarang2 = input.nextDouble();
       
        System.out.println("==========================");
        System.out.println("Nama Barang: " + namabarang1);
        System.out.println("Harga Barang: " + hargabarang1);
        System.out.println("Nama Barang: " + namabarang2);
        System.out.println("Harga Barang: " + hargabarang1);
        System.out.println("==========================");
        System.out.println("Barang yang sudah dibeli." + namabarang1 + " dan " + namabarang2);
        System.out.println("Total harga barang: " + hargabarang1 + " dan " + hargabarang2);


    }
    
}
