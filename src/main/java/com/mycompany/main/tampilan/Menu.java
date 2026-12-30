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
 * @author Bahay
 */
public class Menu {

    /* I.S.: -
       F.S.: mengembalikan bilangan bulat >= minNilai yang dibaca dari keyboard (mengulang jika salah) */
    public static int bacaInt(Scanner input, String pesan, int minNilai) {
        int hasil = 0;
        boolean isValid = false;
        String teks;
        while (!isValid) {
            System.out.print(pesan);
            teks = input.nextLine().trim();
            if (teks.matches("\\d{1,9}")) {
                hasil = Integer.parseInt(teks);
                if (hasil >= minNilai) {
                    isValid = true;
                } else {
                    System.out.println("Input minimal bernilai " + minNilai + ".");
                }
            } else {
                System.out.println("Input harus berupa angka (tanpa tanda minus).");
            }
        }
        return hasil;
    }

    /* I.S.: -
       F.S.: mengembalikan bilangan bulat >= 0 yang dibaca dari keyboard */
    public static int bacaInt(Scanner input, String pesan) {
        return bacaInt(input, pesan, 0);
    }

    /* I.S.: -
       F.S.: mengembalikan satu baris teks yang tidak kosong dari keyboard */
    public static String bacaTeks(Scanner input, String pesan) {
        String teks = "";
        boolean isValid = false;
        while (!isValid) {
            System.out.print(pesan);
            teks = input.nextLine().trim();
            if (!teks.isEmpty()) {
                isValid = true;
            } else {
                System.out.println("Input tidak boleh kosong.");
            }
        }
        return teks;
    }

    /* I.S.: -
       F.S.: mengembalikan username valid (3-15 karakter, diawali huruf, hanya huruf/angka/underscore) */
    public static String bacaUsername(Scanner input, String pesan) {
        String username = "";
        boolean isValid = false;
        while (!isValid) {
            System.out.print(pesan);
            username = input.nextLine().trim();
            if (username.matches("[a-zA-Z][a-zA-Z0-9_]{2,14}")) {
                isValid = true;
            } else {
                System.out.println("Username harus 3-15 karakter, diawali huruf, dan hanya boleh huruf, angka, atau underscore (_).");
            }
        }
        return username;
    }

    /* I.S.: -
       F.S.: mengembalikan nama valid yang hanya terdiri dari huruf dan spasi (tidak kosong) */
    public static String bacaNama(Scanner input, String pesan) {
        String nama = "";
        boolean isValid = false;
        while (!isValid) {
            System.out.print(pesan);
            nama = input.nextLine().trim();
            if (nama.matches("[a-zA-Z ]+")) {
                isValid = true;
            } else {
                System.out.println("Nama hanya boleh berisi huruf dan spasi.");
            }
        }
        return nama;
    }

    /* I.S.: -
       F.S.: mengembalikan "Free" (pilihan 1) atau "Premium" (pilihan 2) berdasarkan pilihan pengguna */
    public static String pilihTipeAkun(Scanner input) {
        int pilihanAkun = 0;
        String tipeAkun = "";
        System.out.println("Tipe Akun:");
        System.out.println("1. Free");
        System.out.println("2. Premium");
        while (pilihanAkun != 1 && pilihanAkun != 2) {
            pilihanAkun = bacaInt(input, "Pilih tipe akun (1/2): ", 1);
            if (pilihanAkun == 1) {
                tipeAkun = "Free";
            } else if (pilihanAkun == 2) {
                tipeAkun = "Premium";
            } else {
                System.out.println("Pilihan tidak tersedia. Silakan pilih 1 atau 2.");
            }
        }
        return tipeAkun;
    }

    /* I.S.: -
       F.S.: mengembalikan nama genre yang dipilih dari daftar 9 pilihan (1-9) */
    public static String pilihGenre(Scanner input) {
        String[] daftarGenre = {
            "Pop", "Rock", "Jazz", "R&B", "Hip-Hop",
            "Indie", "Dangdut", "Akustik", "Lainnya"
        };
        int pilihanGenre = 0;
        int i = 0;
        System.out.println("Pilih Genre Musik:");
        while (i < daftarGenre.length) {
            System.out.println((i + 1) + ". " + daftarGenre[i]);
            i++;
        }
        while (pilihanGenre < 1 || pilihanGenre > daftarGenre.length) {
            pilihanGenre = bacaInt(input, "Pilih genre (1-" + daftarGenre.length + "): ", 1);
            if (pilihanGenre < 1 || pilihanGenre > daftarGenre.length) {
                System.out.println("Pilihan tidak tersedia. Silakan pilih 1 sampai " + daftarGenre.length + ".");
            }
        }
        return daftarGenre[pilihanGenre - 1];
    }

    /* I.S.: kode adalah hasil kembalian dari ListRelasi.tambahRelasi (0..3)
       F.S.: pesan status penambahan relasi tercetak ke layar */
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

    /* I.S.: -
       F.S.: program menu berjalan berulang sampai pengguna memilih 0 (Keluar) */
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
                Tampilan.showDaftarPengguna(headPengguna);
                String username = bacaUsername(input, "Username (3-15 karakter): ");
                if (ListPengguna.searchPengguna(headPengguna, username) != null) {
                    System.out.println("Username sudah dipakai.");
                } else {
                    String nama = bacaNama(input, "Nama (huruf saja)       : ");
                    String tipeAkun = pilihTipeAkun(input);
                    NodePengguna newPengguna = new NodePengguna(username, nama, tipeAkun);
                    headPengguna = ListPengguna.insertLastPengguna(headPengguna, newPengguna);
                    System.out.println("Pengguna ditambahkan.");
                }

            } else if (pilihan == 2) {                  // tambah lagu (insert first + masuk BST)
                Tampilan.showDaftarLagu(headLagu);
                int idLagu = bacaInt(input, "ID lagu  : ", 1);
                if (ListLagu.searchLagu(headLagu, idLagu) != null) {
                    System.out.println("ID lagu sudah dipakai.");
                } else {
                    String judul = bacaTeks(input, "Judul    : ");
                    String penyanyi = bacaTeks(input, "Penyanyi : ");
                    String genre = pilihGenre(input);
                    int durasi = bacaInt(input, "Durasi (detik): ", 1);
                    NodeLagu newLagu = new NodeLagu(idLagu, judul, penyanyi, genre, durasi);
                    headLagu = ListLagu.insertFirstLagu(headLagu, newLagu);
                    rootKatalog = Katalog.insertKatalog(rootKatalog, idLagu);
                    System.out.println("Lagu ditambahkan.");
                }

            } else if (pilihan == 3) {                  // tambah relasi (insert sorted)
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    if (ListPengguna.searchPengguna(headPengguna, username) == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        Tampilan.showDaftarLagu(headLagu);
                        if (headLagu != null) {
                            int idLagu = bacaInt(input, "ID lagu  : ", 1);
                            showHasilRelasi(ListRelasi.tambahRelasi(headPengguna, headLagu, username, idLagu));
                        }
                    }
                }

            } else if (pilihan == 4) {                  // hapus pengguna + relasinya
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username yang dihapus: ");
                    if (ListPengguna.searchPengguna(headPengguna, username) == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        headPengguna = ListPengguna.deletePengguna(headPengguna, username);
                        System.out.println("Pengguna dan relasinya dihapus.");
                    }
                }

            } else if (pilihan == 5) {                  // hapus lagu + relasinya + BST
                Tampilan.showDaftarLagu(headLagu);
                if (headLagu != null) {
                    int idLagu = bacaInt(input, "ID lagu yang dihapus: ", 1);
                    if (ListLagu.searchLagu(headLagu, idLagu) == null) {
                        System.out.println("Lagu tidak ditemukan.");
                    } else {
                        ListRelasi.deleteRelasiByLagu(headPengguna, idLagu);
                        headLagu = ListLagu.deleteLagu(headLagu, idLagu);
                        rootKatalog = Katalog.deleteKatalog(rootKatalog, idLagu);
                        System.out.println("Lagu dan semua relasinya dihapus.");
                    }
                }

            } else if (pilihan == 6) {                  // hapus satu relasi dari playlist
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
                    if (targetPengguna == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        Tampilan.showPlaylistPengguna(targetPengguna);
                        if (targetPengguna.firstRelasi != null) {
                            int idLagu = bacaInt(input, "ID lagu yang dihapus dari playlist: ", 1);
                            if (!ListRelasi.isRelasiExist(targetPengguna, idLagu)) {
                                System.out.println("Lagu tidak ada di playlist pengguna ini.");
                            } else {
                                targetPengguna.firstRelasi = ListRelasi.deleteRelasi(targetPengguna.firstRelasi, idLagu);
                                System.out.println("Relasi dihapus.");
                            }
                        }
                    }
                }

            } else if (pilihan == 7) {                  // cari pengguna
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
                    if (targetPengguna == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        Tampilan.showPengguna(targetPengguna);
                    }
                }

            } else if (pilihan == 8) {                  // cari lagu
                Tampilan.showDaftarLagu(headLagu);
                if (headLagu != null) {
                    int idLagu = bacaInt(input, "ID lagu : ", 1);
                    NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
                    if (targetLagu == null) {
                        System.out.println("Lagu tidak ditemukan.");
                    } else {
                        Tampilan.showLagu(targetLagu);
                    }
                }

            } else if (pilihan == 9) {                  // cek apakah pengguna dan lagu berelasi
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
                    if (targetPengguna == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        Tampilan.showDaftarLagu(headLagu);
                        if (headLagu != null) {
                            int idLagu = bacaInt(input, "ID lagu  : ", 1);
                            if (ListLagu.searchLagu(headLagu, idLagu) == null) {
                                System.out.println("Lagu tidak ditemukan.");
                            } else if (ListRelasi.isRelasiExist(targetPengguna, idLagu)) {
                                System.out.println("YA, pengguna menyimpan lagu tersebut.");
                            } else {
                                System.out.println("TIDAK, pengguna belum menyimpan lagu tersebut.");
                            }
                        }
                    }
                }

            } else if (pilihan == 10) {                 // tampil semua pengguna + lagunya
                Tampilan.showAllPenggunaWithLagu(headPengguna);

            } else if (pilihan == 11) {                 // tampil semua lagu + penggunanya
                Tampilan.showAllLaguWithPengguna(headLagu, headPengguna);

            } else if (pilihan == 12) {                 // tampil katalog (BST): 3 traversal + statistik
                if (rootKatalog == null) {
                    System.out.println("Katalog masih kosong.");
                } else {
                    System.out.println("\n--- Traversal In-Order ---");
                    Tampilan.showKatalogInOrder(rootKatalog);
                    System.out.println("\n--- Traversal Pre-Order ---");
                    Tampilan.showKatalogPreOrder(rootKatalog);
                    System.out.println("\n--- Traversal Post-Order ---");
                    Tampilan.showKatalogPostOrder(rootKatalog);
                    System.out.println();
                    Tampilan.showStatistikKatalog(rootKatalog);
                }

            } else if (pilihan == 13) {                 // jumlah lagu milik pengguna
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
                    if (targetPengguna == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        System.out.println("Jumlah lagu: " + ListRelasi.countLaguOfPengguna(targetPengguna));
                    }
                }

            } else if (pilihan == 14) {                 // jumlah pengguna dari lagu
                Tampilan.showDaftarLagu(headLagu);
                if (headLagu != null) {
                    int idLagu = bacaInt(input, "ID lagu : ", 1);
                    if (ListLagu.searchLagu(headLagu, idLagu) == null) {
                        System.out.println("Lagu tidak ditemukan.");
                    } else {
                        System.out.println("Jumlah pengguna: " + ListRelasi.countPenggunaOfLagu(headPengguna, idLagu));
                    }
                }

            } else if (pilihan == 15) {                 // putar lagu (BST)
                Tampilan.showDaftarLagu(headLagu);
                if (headLagu != null) {
                    int idLagu = bacaInt(input, "ID lagu yang diputar: ", 1);
                    int jumlahDiputar = FiturKhusus.putarLagu(rootKatalog, idLagu);
                    if (jumlahDiputar == -1) {
                        System.out.println("Lagu tidak ada di katalog.");
                    } else {
                        NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
                        if (targetLagu != null) {
                            System.out.println("Memutar: " + targetLagu.judul + " (sudah diputar " + jumlahDiputar + " kali)");
                        }
                    }
                }

            } else if (pilihan == 16) {                 // lagu paling banyak disimpan (mendukung seri)
                int maxPenyimpan = FiturKhusus.maxJumlahPenyimpan(headLagu, headPengguna);
                NodeLagu[] daftarMaxLagu = FiturKhusus.laguPalingBanyakDisimpan(headLagu, headPengguna);
                Tampilan.showLaguPalingBanyakDisimpan(daftarMaxLagu, maxPenyimpan);

            } else if (pilihan == 17) {                 // rekomendasi lagu
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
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
                }

            } else if (pilihan == 18) {                 // total durasi playlist
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
                    String username = bacaTeks(input, "Username : ");
                    NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
                    if (targetPengguna == null) {
                        System.out.println("Pengguna tidak ditemukan.");
                    } else {
                        System.out.println("Total durasi playlist: "
                                + Tampilan.formatDurasi(FiturKhusus.totalDurasi(targetPengguna)));
                    }
                }

            } else if (pilihan == 19) {                 // top 5 trending (opsional)
                NodeKatalog[] top = new NodeKatalog[5];
                FiturOpsional.kumpulkanTop5(rootKatalog, top);
                Tampilan.showTop5(top, headLagu);

            } else if (pilihan == 20) {                 // lagu sama dua pengguna (opsional)
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null && headPengguna.next == null) {
                    System.out.println("Minimal harus ada 2 pengguna untuk dibandingkan.");
                } else if (headPengguna != null) {
                    String usernameA = bacaTeks(input, "Username pertama : ");
                    String usernameB = bacaTeks(input, "Username kedua   : ");
                    if (usernameA.equals(usernameB)) {
                        System.out.println("Masukkan dua username yang berbeda.");
                    } else {
                        NodePengguna penggunaA = ListPengguna.searchPengguna(headPengguna, usernameA);
                        NodePengguna penggunaB = ListPengguna.searchPengguna(headPengguna, usernameB);
                        if (penggunaA == null || penggunaB == null) {
                            System.out.println("Salah satu pengguna tidak ditemukan.");
                        } else {
                            Tampilan.showLaguSama(penggunaA, penggunaB);
                        }
                    }
                }

            } else if (pilihan == 21) {                 // mode acak (opsional)
                Tampilan.showDaftarPengguna(headPengguna);
                if (headPengguna != null) {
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
                }

            } else if (pilihan == 22) {                 // data contoh
                if (headPengguna != null || headLagu != null || rootKatalog != null) {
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

            } else if (pilihan == 23) {                 // cari node katalog (BST)
                Tampilan.showDaftarLagu(headLagu);
                if (rootKatalog != null) {
                    int idLagu = bacaInt(input, "ID lagu yang dicari di katalog (BST): ", 1);
                    NodeKatalog targetKatalog = Katalog.searchKatalog(rootKatalog, idLagu);
                    if (targetKatalog == null) {
                        System.out.println("Lagu tidak ditemukan di katalog (BST).");
                    } else {
                        NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
                        if (targetLagu != null) {
                            System.out.printf("Ditemukan di BST: [%d] %s | Jumlah diputar: %d kali%n",
                                    targetKatalog.idLagu, targetLagu.judul, targetKatalog.jumlahDiputar);
                        } else {
                            System.out.printf("Ditemukan di BST: ID %d | Jumlah diputar: %d kali%n",
                                    targetKatalog.idLagu, targetKatalog.jumlahDiputar);
                        }
                    }
                }

            } else if (pilihan != 0) {
                System.out.println("Menu tidak dikenal.");
            }
        } while (pilihan != 0);

        System.out.println("Sampai jumpa!");
    }
}