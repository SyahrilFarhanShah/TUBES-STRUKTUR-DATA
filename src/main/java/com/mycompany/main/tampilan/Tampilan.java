/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.tampilan;

import com.mycompany.main.fitur.FiturKhusus;
import com.mycompany.main.lagu.ListLagu;
import com.mycompany.main.model.NodeKatalog;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.model.NodeRelasi;
import com.mycompany.main.relasi.ListRelasi;

/**
 *
 * @author YOGA
 */
public class Tampilan {

    public static void showMenu() {
        System.out.println();
        System.out.println("=========== PLAYLIST STREAMING MUSIK ===========");
        System.out.println(" 1. Tambah pengguna          12. Tampil katalog (BST)");
        System.out.println(" 2. Tambah lagu              13. Jumlah lagu milik pengguna");
        System.out.println(" 3. Simpan lagu ke playlist  14. Jumlah pengguna dari lagu");
        System.out.println(" 4. Hapus pengguna           15. Putar lagu");
        System.out.println(" 5. Hapus lagu               16. Lagu paling banyak disimpan");
        System.out.println(" 6. Hapus lagu dari playlist 17. Rekomendasi lagu");
        System.out.println(" 7. Cari pengguna            18. Total durasi playlist");
        System.out.println(" 8. Cari lagu                19. Top 5 lagu trending");
        System.out.println(" 9. Cek pengguna-lagu        20. Lagu sama dua pengguna");
        System.out.println("10. Tampil pengguna+lagu     21. Mode acak (shuffle)");
        System.out.println("11. Tampil lagu+pengguna     22. Isi data contoh");
        System.out.println(" 0. Keluar");
        System.out.println("================================================");
    }

    public static String formatDurasi(int detik) {
        int menit = detik / 60;
        int sisaDetik = detik % 60;
        String teks = menit + ":" + (sisaDetik < 10 ? "0" : "") + sisaDetik;
        return teks;
    }

    public static void showPengguna(NodePengguna pengguna) {
        System.out.printf("Username: %s | Nama: %s | Akun: %s | Jumlah lagu: %d%n",
                pengguna.username, pengguna.nama, pengguna.tipeAkun,
                ListRelasi.countLaguOfPengguna(pengguna));
    }

    public static void showLagu(NodeLagu lagu) {
        System.out.printf("[%d] %s - %s | Genre: %s | Durasi: %s%n",
                lagu.idLagu, lagu.judul, lagu.penyanyi, lagu.genre, formatDurasi(lagu.durasi));
    }

    public static void showAllPenggunaWithLagu(NodePengguna headPengguna) {
        NodePengguna currentPengguna = headPengguna;
        NodeRelasi currentRelasi;
        if (currentPengguna == null) {
            System.out.println("Belum ada pengguna.");
        }
        while (currentPengguna != null) {
            System.out.printf("%n%s (%s) - akun %s%n", currentPengguna.nama, currentPengguna.username,
                    currentPengguna.tipeAkun);
            currentRelasi = currentPengguna.firstRelasi;
            if (currentRelasi == null) {
                System.out.println("   (playlist kosong)");
            }
            while (currentRelasi != null) {
                System.out.printf("   - [%d] %-18s %-10s %-6s %s%n", currentRelasi.lagu.idLagu,
                        currentRelasi.lagu.judul, currentRelasi.lagu.penyanyi, currentRelasi.lagu.genre,
                        formatDurasi(currentRelasi.lagu.durasi));
                currentRelasi = currentRelasi.next;
            }
            currentPengguna = currentPengguna.next;
        }
    }

    public static void showAllLaguWithPengguna(NodeLagu headLagu, NodePengguna headPengguna) {
        NodeLagu currentLagu = headLagu;
        NodePengguna currentPengguna;
        int jumlahPenyimpan;
        if (currentLagu == null) {
            System.out.println("Belum ada lagu.");
        }
        while (currentLagu != null) {
            System.out.println();
            showLagu(currentLagu);
            jumlahPenyimpan = 0;
            currentPengguna = headPengguna;
            while (currentPengguna != null) {
                if (ListRelasi.isRelasiExist(currentPengguna, currentLagu.idLagu)) {
                    System.out.printf("   - %s (%s)%n", currentPengguna.nama, currentPengguna.username);
                    jumlahPenyimpan++;
                }
                currentPengguna = currentPengguna.next;
            }
            if (jumlahPenyimpan == 0) {
                System.out.println("   (belum disimpan siapa pun)");
            }
            currentLagu = currentLagu.next;
        }
    }

    public static void showKatalog(NodeKatalog rootKatalog) {
        if (rootKatalog != null) {
            showKatalog(rootKatalog.left);
            System.out.printf("ID %-5d | diputar %d kali%n", rootKatalog.idLagu, rootKatalog.jumlahDiputar);
            showKatalog(rootKatalog.right);
        }
    }

    public static void showTop5(NodeKatalog[] top, NodeLagu headLagu) {
        int i = 0;
        NodeLagu targetLagu;
        while (i < top.length && top[i] != null) {
            targetLagu = ListLagu.searchLagu(headLagu, top[i].idLagu);
            System.out.printf("%d. [%d] %s - diputar %d kali%n", i + 1, top[i].idLagu,
                    targetLagu.judul, top[i].jumlahDiputar);
            i++;
        }
        if (top[0] == null) {
            System.out.println("Katalog masih kosong.");
        }
    }

    public static void showRekomendasi(NodeLagu headLagu, NodePengguna pengguna, String genre) {
        NodeLagu currentLagu = headLagu;
        int jumlahRekomendasi = 0;
        System.out.println("Genre dominan di playlist " + pengguna.nama + ": " + genre);
        while (currentLagu != null) {
            if (FiturKhusus.isLaguRekomendasi(currentLagu, pengguna, genre)) {
                System.out.print("  > ");
                showLagu(currentLagu);
                jumlahRekomendasi++;
            }
            currentLagu = currentLagu.next;
        }
        if (jumlahRekomendasi == 0) {
            System.out.println("  Tidak ada lagu baru dengan genre tersebut.");
        }
    }

    public static void showLaguSama(NodePengguna penggunaA, NodePengguna penggunaB) {
        NodeRelasi currentRelasi = penggunaA.firstRelasi;
        int jumlahSama = 0;
        while (currentRelasi != null) {
            if (ListRelasi.isRelasiExist(penggunaB, currentRelasi.lagu.idLagu)) {
                System.out.print("  - ");
                showLagu(currentRelasi.lagu);
                jumlahSama++;
            }
            currentRelasi = currentRelasi.next;
        }
        if (jumlahSama == 0) {
            System.out.println("  Tidak ada lagu yang sama.");
        }
    }
}