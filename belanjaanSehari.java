
import java.util.Scanner;

public class belanjaanSehari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Selamat datang di toko kami");
        System.out.println("Silahkan masukkan data belanjaan anda");
        String a = "==========================";
        
        System.out.println("Nama barang :");
        String barang = input.nextLine();
        System.out.println(a);

        System.out.println("Harga: " + barang);
        int hargaBarang = input.nextInt();
        System.out.println(a);

        System.out.println("Jumlah: " + barang);
        int jumlahBarang = input.nextInt();
        System.out.println(a);

        int totalHargaBarang = hargaBarang * jumlahBarang;
        System.out.println("total:" + totalHargaBarang);
        System.out.println(a);

        System.out.println("Pembayaran:");
        int pembayaran = input.nextInt();
        System.out.println(a);
        if (pembayaran < totalHargaBarang) {
            System.out.println("Uang anda tidak cukup");
            return;
        }
        int kembalian = pembayaran - totalHargaBarang;
        System.out.println("kembalian: " + kembalian);
    }
}
