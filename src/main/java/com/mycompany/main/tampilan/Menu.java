/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.tampilan;

import com.mycompany.main.fitur.FiturKhusus;
import com.mycompany.main.fitur.FiturOpsional;
import com.mycompany.main.katalog.Katalog;
import com.mycompany.main.lagu.ListLagu;
import com.mycompany.main.model.NodeKatalog;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.pengguna.ListPengguna;
import com.mycompany.main.relasi.ListRelasi;
import java.util.Scanner;

/**
 *
 * @author YOGA
 */
public class Menu {

  /* I.S.: -   F.S.: mengembalikan bilangan bulat yang dibaca dari keyboard (mengulang jika salah) */
  public static int bacaInt(Scanner input, String pesan) {
    int hasil = 0;
    boolean isValid = false;
    String teks;
    while (!isValid) {
      System.out.print(pesan);
      teks = input.nextLine().trim();
      if (teks.matches("\\d{1,9}")) {
        hasil = Integer.parseInt(teks);
        isValid = true;
      } else {
        System.out.println("Input harus berupa angka (tanpa tanda minus).");
      }
    }
    return hasil;
  }

  // fungsinya buat nunjukin daftar lagu ketika diminta untuk menginput id lagu.
  public static void showDaftarLagu(NodeLagu headLagu) {
    System.out.println("\n===== DAFTAR LAGU =====");

    if (headLagu == null) {
        System.out.println("Belum ada lagu.");
        return;
    }

    System.out.printf("%-8s %-20s %-15s%n", "ID", "Judul", "Penyanyi");

    NodeLagu bantu = headLagu;

    while (bantu != null) {
        System.out.printf("%-8d %-20s %-15s%n",
                bantu.idLagu, bantu.judul, bantu.penyanyi);

        bantu = bantu.next;
    }

    System.out.println("========================");
}

  /* I.S.: -   F.S.: mengembalikan satu baris teks dari keyboard */
  public static String bacaTeks(Scanner input, String pesan) {
    System.out.print(pesan);
    return input.nextLine().trim();
  }

  /* I.S.: -   F.S.: pesan sesuai kode hasil ListRelasi.tambahRelasi tercetak */
  public static void showHasilRelasi(int kode) {
    if (kode == 0) {
      System.out.println("Lagu berhasil disimpan ke playlist.");
    } else if (kode == 1) {
      System.out.println("Pengguna tidak ditemukan.");
    } else if (kode == 2) {
      System.out.println("Lagu tidak ditemukan.");
    } else {
      System.out.println("Lagu sudah ada di playlist pengguna ini.");
    }
  }

  /* I.S.: -   F.S.: program berjalan sampai pengguna memilih 0 (Keluar) */
  public static void jalankanMenu() {
    Scanner input = new Scanner(System.in);
    NodePengguna headPengguna = null;
    NodeLagu headLagu = null;
    NodeKatalog rootKatalog = null;
    int pilihan;

    do {
      Tampilan.showMenu();
      pilihan = bacaInt(input, "Pilih menu: ");

      if (pilihan == 1) {                         // tambah pengguna (insert last)
        String username = bacaTeks(input, "Username : ");
        if (ListPengguna.searchPengguna(headPengguna, username) != null) {
          System.out.println("Username sudah dipakai.");
        } else {
        String nama = bacaTeks(input, "Nama     : ");
        System.out.println("Tipe Akun:");
        System.out.println("1. Free");
        System.out.println("2. Premium");

        int pilihanAkun;
        String tipeAkun = "";

        do {
          pilihanAkun = bacaInt(input, "Pilih tipe akun: ");

        if (pilihanAkun == 1) {
            tipeAkun = "Free";
        } else if (pilihanAkun == 2) {
            tipeAkun = "Premium";
        } else {
            System.out.println("Pilihan tidak tersedia. Silakan pilih 1 atau 2.");
        }
          } while (pilihanAkun != 1 && pilihanAkun != 2);
          NodePengguna newPengguna = new NodePengguna(username, nama, tipeAkun);
          headPengguna = ListPengguna.insertLastPengguna(headPengguna, newPengguna);
          System.out.println("Pengguna ditambahkan.");
        }

      } else if (pilihan == 2) {                  // tambah lagu (insert first + masuk BST)
        int idLagu = bacaInt(input, "ID lagu  : ");
        if (ListLagu.searchLagu(headLagu, idLagu) != null) {
          System.out.println("ID lagu sudah dipakai.");
        } else {
          String judul = bacaTeks(input, "Judul    : ");
          String penyanyi = bacaTeks(input, "Penyanyi : ");
          String genre = bacaTeks(input, "Genre    : ");
          int durasi = bacaInt(input, "Durasi (detik): ");
          NodeLagu newLagu = new NodeLagu(idLagu, judul, penyanyi, genre, durasi);
          headLagu = ListLagu.insertFirstLagu(headLagu, newLagu);
          rootKatalog = Katalog.insertKatalog(rootKatalog, idLagu);
          System.out.println("Lagu ditambahkan.");
        }

      } else if (pilihan == 3) {                  // tambah relasi (insert sorted)
        String username = bacaTeks(input, "Username : ");
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu  : ");
        showHasilRelasi(ListRelasi.tambahRelasi(headPengguna, headLagu, username, idLagu));

      } else if (pilihan == 4) {                  // hapus pengguna + relasinya
        String username = bacaTeks(input, "Username yang dihapus: ");
        if (ListPengguna.searchPengguna(headPengguna, username) == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          headPengguna = ListPengguna.deletePengguna(headPengguna, username);
          System.out.println("Pengguna dan relasinya dihapus.");
        }

      } else if (pilihan == 5) {                  // hapus lagu + relasinya (urutan penting)
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu yang dihapus: ");
        if (ListLagu.searchLagu(headLagu, idLagu) == null) {
          System.out.println("Lagu tidak ditemukan.");
        } else {
          ListRelasi.deleteRelasiByLagu(headPengguna, idLagu);
          headLagu = ListLagu.deleteLagu(headLagu, idLagu);
          rootKatalog = Katalog.deleteKatalog(rootKatalog, idLagu);
          System.out.println("Lagu dan semua relasinya dihapus.");
        }

      } else if (pilihan == 6) {                  // hapus satu relasi
        String username = bacaTeks(input, "Username : ");
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu  : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else if (!ListRelasi.isRelasiExist(targetPengguna, idLagu)) {
          System.out.println("Lagu tidak ada di playlist pengguna ini.");
        } else {
          targetPengguna.firstRelasi = ListRelasi.deleteRelasi(targetPengguna.firstRelasi, idLagu);
          System.out.println("Relasi dihapus.");
        }

      } else if (pilihan == 7) {                  // cari pengguna
        String username = bacaTeks(input, "Username : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          Tampilan.showPengguna(targetPengguna);
        }

      } else if (pilihan == 8) {                  // cari lagu
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu : ");
        NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
        if (targetLagu == null) {
          System.out.println("Lagu tidak ditemukan.");
        } else {
          Tampilan.showLagu(targetLagu);
        }

      } else if (pilihan == 9) {                  // cek apakah pengguna dan lagu berelasi
        String username = bacaTeks(input, "Username : ");
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu  : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else if (ListLagu.searchLagu(headLagu, idLagu) == null) {
          System.out.println("Lagu tidak ditemukan.");
        } else if (ListRelasi.isRelasiExist(targetPengguna, idLagu)) {
          System.out.println("YA, pengguna menyimpan lagu tersebut.");
        } else {
          System.out.println("TIDAK, pengguna belum menyimpan lagu tersebut.");
        }

      } else if (pilihan == 10) {
        Tampilan.showAllPenggunaWithLagu(headPengguna);

      } else if (pilihan == 11) {
        Tampilan.showAllLaguWithPengguna(headLagu, headPengguna);

      } else if (pilihan == 12) {
        if (rootKatalog == null) {
          System.out.println("Katalog masih kosong.");
        }
        Tampilan.showKatalog(rootKatalog);

      } else if (pilihan == 13) {                 // jumlah lagu milik pengguna
        String username = bacaTeks(input, "Username : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          System.out.println("Jumlah lagu: " + ListRelasi.countLaguOfPengguna(targetPengguna));
        }

      } else if (pilihan == 14) {                 // jumlah pengguna dari lagu
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu : ");
        if (ListLagu.searchLagu(headLagu, idLagu) == null) {
          System.out.println("Lagu tidak ditemukan.");
        } else {
          System.out.println("Jumlah pengguna: " + ListRelasi.countPenggunaOfLagu(headPengguna, idLagu));
        }

      } else if (pilihan == 15) {                 // putar lagu (BST)
        showDaftarLagu(headLagu);
        int idLagu = bacaInt(input, "ID lagu yang diputar: ");
        int jumlahDiputar = FiturKhusus.putarLagu(rootKatalog, idLagu);
        if (jumlahDiputar == -1) {
          System.out.println("Lagu tidak ada di katalog.");
        } else {
          NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
          System.out.println("Memutar: " + targetLagu.judul + " (sudah diputar " + jumlahDiputar + " kali)");
        }

      } else if (pilihan == 16) {                 // lagu paling banyak disimpan
        NodeLagu maxLagu = FiturKhusus.laguPalingBanyakDisimpan(headLagu, headPengguna);
        if (maxLagu == null) {
          System.out.println("Belum ada lagu yang disimpan pengguna.");
        } else {
          Tampilan.showLagu(maxLagu);
          System.out.println("Disimpan oleh " + ListRelasi.countPenggunaOfLagu(headPengguna, maxLagu.idLagu)
              + " pengguna.");
        }

      } else if (pilihan == 17) {                 // rekomendasi
        String username = bacaTeks(input, "Username : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          String genre = FiturKhusus.genreDominan(targetPengguna);
          if (genre == null) {
            System.out.println("Playlist masih kosong, belum bisa direkomendasikan.");
          } else {
            Tampilan.showRekomendasi(headLagu, targetPengguna, genre);
          }
        }

      } else if (pilihan == 18) {                 // total durasi
        String username = bacaTeks(input, "Username : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          System.out.println("Total durasi playlist: "
              + Tampilan.formatDurasi(FiturKhusus.totalDurasi(targetPengguna)));
        }

      } else if (pilihan == 19) {                 // top 5 trending (opsional)
        NodeKatalog[] top = new NodeKatalog[5];
        FiturOpsional.kumpulkanTop5(rootKatalog, top);
        Tampilan.showTop5(top, headLagu);

      } else if (pilihan == 20) {                 // lagu sama dua pengguna (opsional)
        String usernameA = bacaTeks(input, "Username pertama : ");
        String usernameB = bacaTeks(input, "Username kedua   : ");
        NodePengguna penggunaA = ListPengguna.searchPengguna(headPengguna, usernameA);
        NodePengguna penggunaB = ListPengguna.searchPengguna(headPengguna, usernameB);
        if (penggunaA == null || penggunaB == null) {
          System.out.println("Salah satu pengguna tidak ditemukan.");
        } else {
          Tampilan.showLaguSama(penggunaA, penggunaB);
        }

      } else if (pilihan == 21) {                 // mode acak (opsional)
        String username = bacaTeks(input, "Username : ");
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        if (targetPengguna == null) {
          System.out.println("Pengguna tidak ditemukan.");
        } else {
          NodeLagu[] urutanAcak = FiturOpsional.shuffleLagu(targetPengguna);
          int i = 0;
          if (urutanAcak.length == 0) {
            System.out.println("Playlist kosong.");
          }
          while (i < urutanAcak.length) {
            int jumlahDiputar = FiturKhusus.putarLagu(rootKatalog, urutanAcak[i].idLagu);
            System.out.println((i + 1) + ". " + urutanAcak[i].judul + " (diputar " + jumlahDiputar + " kali)");
            i++;
          }
        }

      } else if (pilihan == 22) {                 // data contoh
        if (headPengguna != null || headLagu != null) {
          System.out.println("Data contoh hanya bisa dimuat saat data masih kosong.");
        } else {
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(103, "Hujan Malam", "Dimas", "Jazz", 240));
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(101, "Senja di Kota", "Rani", "Pop", 215));
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(105, "Tepi Pantai", "Dimas", "Pop", 190));
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(102, "Langkah Baru", "Rani", "Pop", 198));
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(104, "Bara", "Kiki", "Rock", 205));
          headLagu = ListLagu.insertFirstLagu(headLagu, new NodeLagu(106, "Gema", "Kiki", "Rock", 260));
          rootKatalog = Katalog.insertKatalog(rootKatalog, 103);
          rootKatalog = Katalog.insertKatalog(rootKatalog, 101);
          rootKatalog = Katalog.insertKatalog(rootKatalog, 105);
          rootKatalog = Katalog.insertKatalog(rootKatalog, 102);
          rootKatalog = Katalog.insertKatalog(rootKatalog, 104);
          rootKatalog = Katalog.insertKatalog(rootKatalog, 106);
          headPengguna = ListPengguna.insertLastPengguna(headPengguna, new NodePengguna("rina", "Rina", "Premium"));
          headPengguna = ListPengguna.insertLastPengguna(headPengguna, new NodePengguna("budi", "Budi", "Free"));
          headPengguna = ListPengguna.insertLastPengguna(headPengguna, new NodePengguna("sari", "Sari", "Free"));
          ListRelasi.tambahRelasi(headPengguna, headLagu, "rina", 102);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "rina", 101);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "rina", 103);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "budi", 101);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "budi", 104);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "sari", 101);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "sari", 102);
          ListRelasi.tambahRelasi(headPengguna, headLagu, "sari", 105);
          System.out.println("Data contoh dimuat: 3 pengguna, 6 lagu, 8 relasi.");
        }

      } else if (pilihan != 0) {
        System.out.println("Menu tidak dikenal.");
      }
    } while (pilihan != 0);

    System.out.println("Sampai jumpa!");
  }
}


    