/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.fitur;

import com.mycompany.main.model.NodeKatalog;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.model.NodeRelasi;
import com.mycompany.main.relasi.ListRelasi;
import java.util.Random;

/**
 *
 * @author Bahay
 */
public class FiturOpsional {

    /* I.S.: top berisi array NodeKatalog (isi awal null), terurut menurun menurut jumlahDiputar;
             node adalah node BST
       F.S.: node dengan jumlahDiputar > 0 disisipkan ke posisi yang sesuai jika masuk 5 besar */
    public static void updateTop5(NodeKatalog[] top, NodeKatalog node) {
        int posisi = 0;
        int i;
        if (node.jumlahDiputar > 0) {
            while (posisi < top.length && top[posisi] != null && top[posisi].jumlahDiputar >= node.jumlahDiputar) {
                posisi++;
            }
            if (posisi < top.length) {
                i = top.length - 1;
                while (i > posisi) {
                    top[i] = top[i - 1];
                    i--;
                }
                top[posisi] = node;
            }
        }
    }

    /* I.S.: rootKatalog boleh kosong; top array kosong (null semua)
       F.S.: top berisi hingga 5 node dengan jumlahDiputar > 0 terbesar (menurun) */
    public static void kumpulkanTop5(NodeKatalog rootKatalog, NodeKatalog[] top) {
        if (rootKatalog != null) {
            kumpulkanTop5(rootKatalog.left, top);
            updateTop5(top, rootKatalog);
            kumpulkanTop5(rootKatalog.right, top);
        }
    }

    /* I.S.: pengguna sudah ada
       F.S.: mengembalikan array lagu playlist pengguna dengan urutan acak (Fisher-Yates);
             array kosong jika playlist kosong */
    public static NodeLagu[] shuffleLagu(NodePengguna pengguna) {
        int jumlahLagu = ListRelasi.countLaguOfPengguna(pengguna);
        NodeLagu[] hasilAcak = new NodeLagu[jumlahLagu];
        NodeRelasi currentRelasi = pengguna.firstRelasi;
        Random random = new Random();
        int indeks = 0;
        int indeksAcak;
        NodeLagu tampung;
        while (currentRelasi != null) {
            hasilAcak[indeks] = currentRelasi.lagu;
            indeks++;
            currentRelasi = currentRelasi.next;
        }
        indeks = jumlahLagu - 1;
        while (indeks > 0) {
            indeksAcak = random.nextInt(indeks + 1);
            tampung = hasilAcak[indeks];
            hasilAcak[indeks] = hasilAcak[indeksAcak];
            hasilAcak[indeksAcak] = tampung;
            indeks--;
        }
        return hasilAcak;
    }
}