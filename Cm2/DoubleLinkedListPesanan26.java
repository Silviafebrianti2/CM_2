package Cm2;
public class DoubleLinkedListPesanan26 {
    NodePesanan26 head;
    NodePesanan26 tail;
    int size;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(int kode, String nama, int harga) {
        Pesanan26 p = new Pesanan26(kode, nama, harga);
        NodePesanan26 newNode = new NodePesanan26(tail, p, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
        System.out.println("Pesanan berhasil ditambahkan!");
    }

    public void bubbleSortByNamaPesanan() {
        if (head == null) return;

        boolean swapped;
        do {
            swapped = false;
            NodePesanan26 current = head;

            while (current.next != null) {
                if (current.pesanan.namaPesanan.compareToIgnoreCase(current.next.pesanan.namaPesanan) > 0) {
                    Pesanan26 temp = current.pesanan;
                    current.pesanan = current.next.pesanan;
                    current.next.pesanan = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void laporanPesanan() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan!");
            return;
        }

        bubbleSortByNamaPesanan();

        System.out.println("=================================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("=================================================");
        System.out.printf("%-15s %-20s %-10s\n", "Kode", "Nama Pesanan", "Harga");

        NodePesanan26 current = head;
        while (current != null) {
            System.out.printf("%-15d %-20s %-10d\n",
                    current.pesanan.kodePesanan,
                    current.pesanan.namaPesanan,
                    current.pesanan.harga);
            current = current.next;
        }

        System.out.println("=================================================");
        System.out.println("Total Pendapatan: " + hitungTotalPendapatan());
    }

    public int hitungTotalPendapatan() {
        int total = 0;
        NodePesanan26 current = head;
        while (current != null) {
            total += current.pesanan.harga;
            current = current.next;
        }
        return total;
    }
}
