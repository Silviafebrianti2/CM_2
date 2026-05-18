package Cm2;
import java.util.Scanner;

public class MainRoyalDelish26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DoubleLinkedListAntrian26 antrian = new DoubleLinkedListAntrian26();
        DoubleLinkedListPesanan26 pesanan = new DoubleLinkedListPesanan26();

        int pilih;

        do {
            System.out.println("\n==============================");
            System.out.println("SISTEM ANTRIAN ROYAL DELISH");
            System.out.println("==============================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan Nama Pembeli: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan No HP: ");
                    String noHp = sc.nextLine();
                    antrian.tambahAntrian(nama, noHp);
                    break;

                case 2:
                    antrian.cetakAntrian();
                    break;

                case 3:
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong!");
                        break;
                    }

                    System.out.print("Masukkan Nomor Antrian yang dihapus: ");
                    int noAntrian = sc.nextInt();
                    sc.nextLine();

                    NodeAntrian26 target = antrian.cariAntrian(noAntrian);
                    if (target == null) {
                        System.out.println("Nomor antrian tidak ditemukan!");
                        break;
                    }

                    System.out.println("Pembeli: " + target.pembeli.namaPembeli);

                    System.out.print("Masukkan Kode Pesanan: ");
                    int kode = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Masukkan Nama Pesanan: ");
                    String namaPesanan = sc.nextLine();
                    System.out.print("Masukkan Harga Pesanan: ");
                    int harga = sc.nextInt();

                    pesanan.tambahPesanan(kode, namaPesanan, harga);

                    antrian.hapusAntrian(noAntrian);
                    break;

                case 4:
                    pesanan.laporanPesanan();
                    break;

                case 5:
                    System.out.println("Terima kasih sudah menggunakan sistem Royal Delish!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (pilih != 5);
        sc.close();
    }
}
