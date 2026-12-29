/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.pengguna;

import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.relasi.ListRelasi;

/**
 *
 * @author Bahay
 */
public class ListPengguna {

    /* I.S.: headPengguna boleh kosong; newPengguna sudah teralokasi
       F.S.: newPengguna disisipkan di akhir list (insert last), mengembalikan headPengguna terbaru */
    public static NodePengguna insertLastPengguna(NodePengguna headPengguna, NodePengguna newPengguna) {
        NodePengguna currentPengguna;
        if (headPengguna == null) {
            headPengguna = newPengguna;
        } else {
            currentPengguna = headPengguna;
            while (currentPengguna.next != null) {
                currentPengguna = currentPengguna.next;
            }
            currentPengguna.next = newPengguna;
        }
        return headPengguna;
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: mengembalikan node pengguna dengan username yang sesuai, atau null jika tidak ditemukan */
    public static NodePengguna searchPengguna(NodePengguna headPengguna, String username) {
        NodePengguna currentPengguna = headPengguna;
        boolean isFound = false;
        while (currentPengguna != null && !isFound) {
            if (currentPengguna.username.equals(username)) {
                isFound = true;
            } else {
                currentPengguna = currentPengguna.next;
            }
        }
        return currentPengguna;
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: jika username ditemukan, seluruh relasi pengguna dan node pengguna dihapus;
             mengembalikan headPengguna terbaru */
    public static NodePengguna deletePengguna(NodePengguna headPengguna, String username) {
        NodePengguna currentPengguna = headPengguna;
        NodePengguna previousPengguna = null;
        boolean isFound = false;
        while (currentPengguna != null && !isFound) {
            if (currentPengguna.username.equals(username)) {
                isFound = true;
            } else {
                previousPengguna = currentPengguna;
                currentPengguna = currentPengguna.next;
            }
        }
        if (isFound) {
            currentPengguna.firstRelasi = ListRelasi.deleteAllRelasi(currentPengguna.firstRelasi);
            if (previousPengguna == null) {
                headPengguna = currentPengguna.next;
            } else {
                previousPengguna.next = currentPengguna.next;
            }
            currentPengguna.next = null;
        }
        return headPengguna;
    }
}