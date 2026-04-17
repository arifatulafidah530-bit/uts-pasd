import java.util.Scanner;

class Mahasiswa06 {
    String nim, nama, prodi;

    Mahasiswa06(String nim, String nama, String prodi) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
    }

    void tampil() {
        System.out.println("NIM: " + nim + " | Nama: " + nama + " | Prodi: " + prodi);
    }
}

class Buku06 {
    String kode, judul;
    int tahun;

    Buku06(String kode, String judul, int tahun) {
        this.kode = kode;
        this.judul = judul;
        this.tahun = tahun;
    }

    void tampil() {
        System.out.println("Kode: " + kode + " | Judul: " + judul + " | Tahun: " + tahun);
    }
}

class Peminjaman06 {
    Mahasiswa06 mhs;
    Buku06 buku;
    int lamaPinjam, denda, terlambat;

    Peminjaman06(Mahasiswa06 mhs, Buku06 buku, int lamaPinjam) {
        this.mhs = mhs;
        this.buku = buku;
        this.lamaPinjam = lamaPinjam;
        hitungDenda();
    }

    void hitungDenda() {
        if (lamaPinjam > 5) {
            terlambat = lamaPinjam - 5;
            denda = terlambat * 2000;
        } else {
            terlambat = 0;
            denda = 0;
        }
    }

    void tampil() {
        System.out.println(
            mhs.nama + " | " + buku.judul +
            " | Lama: " + lamaPinjam +
            " | Terlambat: " + terlambat +
            " | Denda: " + denda
        );
    }
}

public class CmMainModif06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Mahasiswa06[] mhs = {
            new Mahasiswa06("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa06("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa06("22003", "Citra", "Sistem Informasi Bisnis")
        };

        Buku06[] buku = {
            new Buku06("B001", "Algoritma", 2020),
            new Buku06("B002", "Basis Data", 2019),
            new Buku06("B003", "Pemrograman", 2021),
            new Buku06("B004", "Fisika", 2024)
        };

        Peminjaman06[] pinjam = {
            new Peminjaman06(mhs[0], buku[0], 7),
            new Peminjaman06(mhs[1], buku[1], 3),
            new Peminjaman06(mhs[2], buku[2], 10),
            new Peminjaman06(mhs[2], buku[3], 6),
            new Peminjaman06(mhs[0], buku[1], 4)
        };

        int pilih;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("6. Tampilkan Peminjaman Terlambat"); // tambahan menu
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {

                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa06 m : mhs) m.tampil();
                    break;

                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku06 b : buku) b.tampil();
                    break;

                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman06 p : pinjam) p.tampil();
                    break;

                case 4:
                    for (int i = 1; i < pinjam.length; i++) {
                        Peminjaman06 temp = pinjam[i];
                        int j = i - 1;

                        while (j >= 0 && pinjam[j].denda < temp.denda) {
                            pinjam[j + 1] = pinjam[j];
                            j--;
                        }
                        pinjam[j + 1] = temp;
                    }

                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman06 p : pinjam) p.tampil();
                    break;

                case 5:
                    for (int i = 1; i < pinjam.length; i++) {
                        Peminjaman06 temp = pinjam[i];
                        int j = i - 1;

                        while (j >= 0 && pinjam[j].mhs.nim.compareTo(temp.mhs.nim) > 0) {
                            pinjam[j + 1] = pinjam[j];
                            j--;
                        }
                        pinjam[j + 1] = temp;
                    }

                    System.out.print("Masukkan NIM: ");
                    String cari = sc.next();

                    int left = 0, right = pinjam.length - 1;
                    boolean ketemu = false;

                    while (left <= right) {
                        int mid = (left + right) / 2;

                        if (pinjam[mid].mhs.nim.equals(cari)) {
                            pinjam[mid].tampil();
                            ketemu = true;
                            break;
                        } else if (pinjam[mid].mhs.nim.compareTo(cari) < 0) {
                            left = mid + 1;
                        } else {
                            right = mid - 1;
                        }
                    }

                    if (!ketemu) {
                        System.out.println("Data tidak ditemukan");
                    }
                    break;

                case 6:
                    System.out.println("\nData Peminjaman Terlambat:");
                    boolean ada = false;

                    for (Peminjaman06 p : pinjam) {
                        if (p.terlambat > 0) { // kondisi tambahan: hanya yang terlambat
                            p.tampil();
                            ada = true;
                        }
                    }

                    if (!ada) {
                        System.out.println("Tidak ada peminjaman yang terlambat");
                    }
                    break;
            }

        } while (pilih != 0);

        sc.close();
    }
}