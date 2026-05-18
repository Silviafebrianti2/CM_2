package Cm2;
public class DoubleLinkedListAntrian26 {
    NodeAntrian26 head;
    NodeAntrian26 tail;
    int size;
    int nomorOtomatis = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahAntrian(String nama, String noHp) {
        Pembeli26 p = new Pembeli26(nama, noHp);
        NodeAntrian26 newNode = new NodeAntrian26(tail, nomorOtomatis, p, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
        System.out.println("Data pembeli berhasil ditambahkan dengan nomor antrian: " + nomorOtomatis);
        nomorOtomatis++;
    }

    public void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian masih kosong!");
            return;
        }

        System.out.println("=================================================");
        System.out.println("Daftar Antrian Resto Royal Delish");
        System.out.println("=================================================");
        System.out.printf("%-10s %-20s %-15s\n", "No", "Nama", "No HP");

        NodeAntrian26 current = head;
        while (current != null) {
            System.out.printf("%-10d %-20s %-15s\n",
                    current.noAntrian,
                    current.pembeli.namaPembeli,
                    current.pembeli.noHp);
            current = current.next;
        }
        System.out.println("Total Antrian: " + size);
    }

    public NodeAntrian26 cariAntrian(int noAntrian) {
        NodeAntrian26 current = head;
        while (current != null) {
            if (current.noAntrian == noAntrian) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void hapusAntrian(int noAntrian) {
        NodeAntrian26 target = cariAntrian(noAntrian);

        if (target == null) {
            System.out.println("Nomor antrian tidak ditemukan!");
            return;
        }

        if (target == head && target == tail) {
            head = tail = null;
        } else if (target == head) {
            head = head.next;
            head.prev = null;
        } else if (target == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }

        size--;
        System.out.println("Antrian nomor " + noAntrian + " berhasil dihapus (pembeli menuju kasir).");
    }

    public int getSize() {
        return size;
    }
}