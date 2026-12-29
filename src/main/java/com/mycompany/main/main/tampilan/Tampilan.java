/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.tampilan;

import com.mycompany.main.fitur.FiturKhusus;
import com.mycompany.main.katalog.Katalog;
import com.mycompany.main.lagu.ListLagu;
import com.mycompany.main.model.NodeKatalog;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.model.NodeRelasi;
import com.mycompany.main.relasi.ListRelasi;

/**
 *
 * @author Bahay
 */
public class Tampilan {

    /* I.S.: -
       F.S.: daftar menu utama aplikasi tercetak ke layar */
    public static void showMenu() {
        System.out.println();
        System.out.println("================ PLAYLIST STREAMING MUSIK ================");
        System.out.println(" 1. Tambah pengguna          13. Jumlah lagu milik pengguna");
        System.out.println(" 2. Tambah lagu              14. Jumlah pengguna dari lagu");
        System.out.println(" 3. Simpan lagu ke playlist  15. Putar lagu");
        System.out.println(" 4. Hapus pengguna           16. Lagu paling banyak disimpan");
        System.out.println(" 5. Hapus lagu               17. Rekomendasi lagu");
        System.out.println(" 6. Hapus lagu dari playlist 18. Total durasi playlist");
        System.out.println(" 7. Cari pengguna            19. Top 5 lagu trending");
        System.out.println(" 8. Cari lagu                20. Lagu sama dua pengguna");
        System.out.println(" 9. Cek pengguna-lagu        21. Mode acak (shuffle)");
        System.out.println("10. Tampil pengguna+lagu     22. Isi data contoh");
        System.out.println("11. Tampil lagu+pengguna     23. Cari lagu di katalog (BST)");
        System.out.println("12. Tampil katalog (BST)      0. Keluar");
        System.out.println("==========================================================");
    }

    /* I.S.: detik >= 0
       F.S.: mengembalikan string durasi dalam format menit:detik (contoh 3:05) */
    public static String formatDurasi(int detik) {
        int menit = detik / 60;
        int sisaDetik = detik % 60;
        String teks = menit + ":" + (sisaDetik < 10 ? "0" : "") + sisaDetik;
        return teks;
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: tabel ringkas seluruh pengguna (username, nama, tipe akun) tercetak ke layar */
    public static void showDaftarPengguna(NodePengguna headPengguna) {
        System.out.println("\n===== DAFTAR PENGGUNA =====");
        if (headPengguna == null) {
            System.out.println("Belum ada pengguna.");
        } else {
            System.out.printf("%-15s %-20s %-10s%n", "Username", "Nama", "Tipe Akun");
            NodePengguna bantu = headPengguna;
            while (bantu != null) {
                System.out.printf("%-15s %-20s %-10s%n",
                        bantu.username, bantu.nama, bantu.tipeAkun);
                bantu = bantu.next;
            }
        }
        System.out.println("===========================");
    }

    /* I.S.: headLagu boleh kosong
       F.S.: tabel ringkas seluruh lagu (ID, judul, penyanyi) tercetak ke layar */
    public static void showDaftarLagu(NodeLagu headLagu) {
        System.out.println("\n===== DAFTAR LAGU =====");
        if (headLagu == null) {
            System.out.println("Belum ada lagu.");
        } else {
            System.out.printf("%-8s %-20s %-15s%n", "ID", "Judul", "Penyanyi");
            NodeLagu bantu = headLagu;
            while (bantu != null) {
                System.out.printf("%-8d %-20s %-15s%n",
                        bantu.idLagu, bantu.judul, bantu.penyanyi);
                bantu = bantu.next;
            }
        }
        System.out.println("========================");
    }

    /* I.S.: pengguna sudah ada (tidak null)
       F.S.: tabel ringkas lagu pada playlist pengguna tercetak ke layar */
    public static void showPlaylistPengguna(NodePengguna pengguna) {
        System.out.println("\n===== PLAYLIST " + pengguna.username.toUpperCase() + " =====");
        if (pengguna.firstRelasi == null) {
            System.out.println("Playlist pengguna masih kosong.");
        } else {
            System.out.printf("%-8s %-20s %-15s%n", "ID", "Judul", "Penyanyi");
            NodeRelasi bantu = pengguna.firstRelasi;
            while (bantu != null) {
                System.out.printf("%-8d %-20s %-15s%n",
                        bantu.lagu.idLagu, bantu.lagu.judul, bantu.lagu.penyanyi);
                bantu = bantu.next;
            }
        }
        System.out.println("===========================");
    }

    /* I.S.: pengguna sudah ada (tidak null)
       F.S.: informasi detail seorang pengguna beserta jumlah lagunya tercetak ke layar */
    public static void showPengguna(NodePengguna pengguna) {
        System.out.printf("Username: %s | Nama: %s | Akun: %s | Jumlah lagu: %d%n",
                pengguna.username, pengguna.nama, pengguna.tipeAkun,
                ListRelasi.countLaguOfPengguna(pengguna));
    }

    /* I.S.: lagu sudah ada (tidak null)
       F.S.: informasi detail sebuah lagu tercetak ke layar */
    public static void showLagu(NodeLagu lagu) {
        System.out.printf("[%d] %s - %s | Genre: %s | Durasi: %s%n",
                lagu.idLagu, lagu.judul, lagu.penyanyi, lagu.genre, formatDurasi(lagu.durasi));
    }

    /* I.S.: daftarMaxLagu berisi semua lagu dengan jumlah penyimpan terbanyak (boleh kosong);
             maxPenyimpan >= 0
       F.S.: seluruh lagu yang paling banyak disimpan tercetak ke layar (termasuk jika seri),
             atau pesan jika belum ada lagu yang disimpan siapa pun */
    public static void showLaguPalingBanyakDisimpan(NodeLagu[] daftarMaxLagu, int maxPenyimpan) {
        if (daftarMaxLagu.length == 0 || maxPenyimpan == 0) {
            System.out.println("Belum ada lagu yang disimpan pengguna.");
        } else {
            System.out.println("Lagu paling banyak disimpan (" + maxPenyimpan + " pengguna):");
            int i = 0;
            while (i < daftarMaxLagu.length) {
                System.out.print("  " + (i + 1) + ". ");
                showLagu(daftarMaxLagu[i]);
                i++;
            }
        }
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: seluruh pengguna beserta daftar lagu pada playlist masing-masing tercetak ke layar */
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
                System.out.printf("   - [%d] %-18s %-12s %-10s %s%n", currentRelasi.lagu.idLagu,
                        currentRelasi.lagu.judul, currentRelasi.lagu.penyanyi, currentRelasi.lagu.genre,
                        formatDurasi(currentRelasi.lagu.durasi));
                currentRelasi = currentRelasi.next;
            }
            currentPengguna = currentPengguna.next;
        }
    }

    /* I.S.: headLagu dan headPengguna boleh kosong
       F.S.: seluruh lagu beserta daftar pengguna yang menyimpannya tercetak ke layar */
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

    /* I.S.: rootKatalog boleh kosong
       F.S.: seluruh node BST tercetak secara In-Order (Left - Root - Right) */
    public static void showKatalogInOrder(NodeKatalog rootKatalog) {
        if (rootKatalog != null) {
            showKatalogInOrder(rootKatalog.left);
            System.out.printf("ID %-5d | diputar %d kali%n", rootKatalog.idLagu, rootKatalog.jumlahDiputar);
            showKatalogInOrder(rootKatalog.right);
        }
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: seluruh node BST tercetak secara Pre-Order (Root - Left - Right) */
    public static void showKatalogPreOrder(NodeKatalog rootKatalog) {
        if (rootKatalog != null) {
            System.out.printf("ID %-5d | diputar %d kali%n", rootKatalog.idLagu, rootKatalog.jumlahDiputar);
            showKatalogPreOrder(rootKatalog.left);
            showKatalogPreOrder(rootKatalog.right);
        }
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: seluruh node BST tercetak secara Post-Order (Left - Right - Root) */
    public static void showKatalogPostOrder(NodeKatalog rootKatalog) {
        if (rootKatalog != null) {
            showKatalogPostOrder(rootKatalog.left);
            showKatalogPostOrder(rootKatalog.right);
            System.out.printf("ID %-5d | diputar %d kali%n", rootKatalog.idLagu, rootKatalog.jumlahDiputar);
        }
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: statistik BST (ID minimum, ID maksimum, tinggi pohon, dan jumlah node) tercetak ke layar */
    public static void showStatistikKatalog(NodeKatalog rootKatalog) {
        if (rootKatalog == null) {
            System.out.println("Katalog masih kosong.");
        } else {
            NodeKatalog minNode = Katalog.findMinKatalog(rootKatalog);
            NodeKatalog maxNode = Katalog.findMaxKatalog(rootKatalog);
            int tinggi = Katalog.hitungTinggi(rootKatalog);
            int jumlahNode = Katalog.hitungJumlahNode(rootKatalog);
            System.out.println("--- Statistik Katalog (BST) ---");
            System.out.println("ID Lagu Minimum : " + minNode.idLagu);
            System.out.println("ID Lagu Maksimum: " + maxNode.idLagu);
            System.out.println("Tinggi Pohon    : " + tinggi);
            System.out.println("Jumlah Node     : " + jumlahNode);
        }
    }

    /* I.S.: top berisi maksimal 5 NodeKatalog terurut menurun; headLagu boleh kosong
       F.S.: daftar lagu trending tercetak ke layar, atau pesan jika belum ada lagu diputar */
    public static void showTop5(NodeKatalog[] top, NodeLagu headLagu) {
        int i = 0;
        NodeLagu targetLagu;
        if (top[0] == null) {
            System.out.println("Belum ada lagu yang diputar.");
        } else {
            while (i < top.length && top[i] != null) {
                targetLagu = ListLagu.searchLagu(headLagu, top[i].idLagu);
                if (targetLagu != null) {
                    System.out.printf("%d. [%d] %s - diputar %d kali%n", i + 1, top[i].idLagu,
                            targetLagu.judul, top[i].jumlahDiputar);
                }
                i++;
            }
        }
    }

    /* I.S.: headLagu boleh kosong; pengguna sudah ada; genre tidak null
       F.S.: seluruh lagu bergenre sama yang belum disimpan pengguna tercetak ke layar */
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

    /* I.S.: penggunaA dan penggunaB sudah ada (tidak null)
       F.S.: seluruh lagu yang sama-sama disimpan penggunaA dan penggunaB tercetak ke layar */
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