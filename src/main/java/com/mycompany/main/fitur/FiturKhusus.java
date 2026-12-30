/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.fitur;

import com.mycompany.main.katalog.Katalog;
import com.mycompany.main.model.NodeKatalog;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.model.NodeRelasi;
import com.mycompany.main.relasi.ListRelasi;

/**
 *
 * @author Bahay
 */
public class FiturKhusus {

    /* 1. Memutar lagu.
       I.S.: rootKatalog boleh kosong
       F.S.: jika lagu ada di BST, jumlahDiputar bertambah 1 dan nilai barunya dikembalikan;
             jika tidak ada, mengembalikan -1 */
    public static int putarLagu(NodeKatalog rootKatalog, int idLagu) {
        int hasil = -1;
        NodeKatalog targetKatalog = Katalog.searchKatalog(rootKatalog, idLagu);
        if (targetKatalog != null) {
            targetKatalog.jumlahDiputar++;
            hasil = targetKatalog.jumlahDiputar;
        }
        return hasil;
    }

    /* 2a. Nilai maksimum jumlah pengguna yang menyimpan suatu lagu.
       I.S.: headLagu dan headPengguna boleh kosong
       F.S.: mengembalikan jumlah penyimpan tertinggi di antara seluruh lagu,
             atau 0 jika belum ada lagu yang disimpan siapa pun */
    public static int maxJumlahPenyimpan(NodeLagu headLagu, NodePengguna headPengguna) {
        int maxPenyimpan = 0;
        int jumlahPenyimpan;
        NodeLagu currentLagu = headLagu;
        while (currentLagu != null) {
            jumlahPenyimpan = ListRelasi.countPenggunaOfLagu(headPengguna, currentLagu.idLagu);
            if (jumlahPenyimpan > maxPenyimpan) {
                maxPenyimpan = jumlahPenyimpan;
            }
            currentLagu = currentLagu.next;
        }
        return maxPenyimpan;
    }

    /* 2b. Daftar seluruh lagu yang paling banyak disimpan pengguna (termasuk jika seri).
       I.S.: headLagu dan headPengguna boleh kosong
       F.S.: mengembalikan array berisi semua lagu dengan jumlah penyimpan sama dengan maksimum,
             atau array kosong (panjang 0) jika belum ada lagu yang disimpan siapa pun */
    public static NodeLagu[] laguPalingBanyakDisimpan(NodeLagu headLagu, NodePengguna headPengguna) {
        int maxPenyimpan = maxJumlahPenyimpan(headLagu, headPengguna);
        int jumlahLaguTerbanyak = 0;
        NodeLagu currentLagu = headLagu;

        if (maxPenyimpan > 0) {
            while (currentLagu != null) {
                if (ListRelasi.countPenggunaOfLagu(headPengguna, currentLagu.idLagu) == maxPenyimpan) {
                    jumlahLaguTerbanyak++;
                }
                currentLagu = currentLagu.next;
            }
        }

        NodeLagu[] hasil = new NodeLagu[jumlahLaguTerbanyak];
        if (jumlahLaguTerbanyak > 0) {
            int indeks = 0;
            currentLagu = headLagu;
            while (currentLagu != null) {
                if (ListRelasi.countPenggunaOfLagu(headPengguna, currentLagu.idLagu) == maxPenyimpan) {
                    hasil[indeks] = currentLagu;
                    indeks++;
                }
                currentLagu = currentLagu.next;
            }
        }
        return hasil;
    }

    /* 3a. Genre yang paling sering muncul di playlist pengguna.
       I.S.: pengguna sudah ada
       F.S.: mengembalikan genre dominan (yang pertama ditemukan jika seri),
             atau null jika playlist kosong */
    public static String genreDominan(NodePengguna pengguna) {
        String genreTerbanyak = null;
        int maxHitung = 0;
        int hitung;
        NodeRelasi currentRelasi = pengguna.firstRelasi;
        NodeRelasi pembandingRelasi;
        while (currentRelasi != null) {
            hitung = 0;
            pembandingRelasi = pengguna.firstRelasi;
            while (pembandingRelasi != null) {
                if (pembandingRelasi.lagu.genre.equalsIgnoreCase(currentRelasi.lagu.genre)) {
                    hitung++;
                }
                pembandingRelasi = pembandingRelasi.next;
            }
            if (hitung > maxHitung) {
                maxHitung = hitung;
                genreTerbanyak = currentRelasi.lagu.genre;
            }
            currentRelasi = currentRelasi.next;
        }
        return genreTerbanyak;
    }

    /* 3b. Apakah sebuah lagu layak direkomendasikan?
       I.S.: lagu dan pengguna sudah ada
       F.S.: true jika genre lagu = genre yang diberikan DAN lagu belum disimpan pengguna */
    public static boolean isLaguRekomendasi(NodeLagu lagu, NodePengguna pengguna, String genre) {
        return lagu.genre.equalsIgnoreCase(genre) && !ListRelasi.isRelasiExist(pengguna, lagu.idLagu);
    }

    /* 4. Total durasi playlist seorang pengguna (dalam detik).
       I.S.: pengguna sudah ada
       F.S.: mengembalikan jumlah durasi semua lagu yang ditunjuk relasinya */
    public static int totalDurasi(NodePengguna pengguna) {
        int totalDurasi = 0;
        NodeRelasi currentRelasi = pengguna.firstRelasi;
        while (currentRelasi != null) {
            totalDurasi = totalDurasi + currentRelasi.lagu.durasi;
            currentRelasi = currentRelasi.next;
        }
        return totalDurasi;
    }
}