/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.relasi;

import com.mycompany.main.lagu.ListLagu;
import com.mycompany.main.model.NodeLagu;
import com.mycompany.main.model.NodePengguna;
import com.mycompany.main.model.NodeRelasi;
import com.mycompany.main.pengguna.ListPengguna;

/**
 *
 * @author Bahay
 */
public class ListRelasi {

    /* I.S.: firstRelasi boleh kosong dan terurut menaik menurut idLagu; newRelasi sudah teralokasi
       F.S.: newRelasi disisipkan pada posisi terurut (insert sorted), mengembalikan firstRelasi terbaru */
    public static NodeRelasi insertSortedRelasi(NodeRelasi firstRelasi, NodeRelasi newRelasi) {
        NodeRelasi currentRelasi = firstRelasi;
        NodeRelasi previousRelasi = null;
        while (currentRelasi != null && currentRelasi.lagu.idLagu < newRelasi.lagu.idLagu) {
            previousRelasi = currentRelasi;
            currentRelasi = currentRelasi.next;
        }
        if (previousRelasi == null) {
            newRelasi.next = firstRelasi;
            firstRelasi = newRelasi;
        } else {
            newRelasi.next = currentRelasi;
            previousRelasi.next = newRelasi;
        }
        return firstRelasi;
    }

    /* I.S.: firstRelasi boleh kosong
       F.S.: mengembalikan node relasi yang menunjuk lagu dengan idLagu tersebut, atau null jika tidak ada */
    public static NodeRelasi searchRelasi(NodeRelasi firstRelasi, int idLagu) {
        NodeRelasi currentRelasi = firstRelasi;
        boolean isFound = false;
        while (currentRelasi != null && !isFound) {
            if (currentRelasi.lagu.idLagu == idLagu) {
                isFound = true;
            } else {
                currentRelasi = currentRelasi.next;
            }
        }
        return currentRelasi;
    }

    /* I.S.: pengguna sudah ada (tidak null)
       F.S.: mengembalikan true jika pengguna menyimpan lagu dengan idLagu tersebut, false jika tidak */
    public static boolean isRelasiExist(NodePengguna pengguna, int idLagu) {
        return searchRelasi(pengguna.firstRelasi, idLagu) != null;
    }

    /* I.S.: headPengguna dan headLagu boleh kosong
       F.S.: relasi ditambahkan jika pengguna & lagu ada serta belum berelasi;
             mengembalikan kode status (0=berhasil, 1=pengguna tidak ada, 2=lagu tidak ada, 3=duplikat) */
    public static int tambahRelasi(NodePengguna headPengguna, NodeLagu headLagu, String username, int idLagu) {
        int kode;
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
        if (targetPengguna == null) {
            kode = 1;
        } else if (targetLagu == null) {
            kode = 2;
        } else if (isRelasiExist(targetPengguna, idLagu)) {
            kode = 3;
        } else {
            NodeRelasi newRelasi = new NodeRelasi(targetLagu);
            targetPengguna.firstRelasi = insertSortedRelasi(targetPengguna.firstRelasi, newRelasi);
            kode = 0;
        }
        return kode;
    }

    /* I.S.: firstRelasi boleh kosong
       F.S.: jika relasi dengan idLagu ditemukan, node relasi dihapus; mengembalikan firstRelasi terbaru */
    public static NodeRelasi deleteRelasi(NodeRelasi firstRelasi, int idLagu) {
        NodeRelasi currentRelasi = firstRelasi;
        NodeRelasi previousRelasi = null;
        boolean isFound = false;

        while (currentRelasi != null && !isFound) {
            if (currentRelasi.lagu.idLagu == idLagu) {
                isFound = true;
            } else {
                previousRelasi = currentRelasi;
                currentRelasi = currentRelasi.next;
            }
        }

        if (isFound) {
            if (previousRelasi == null) {
                firstRelasi = currentRelasi.next;
            } else {
                previousRelasi.next = currentRelasi.next;
            }
            currentRelasi.next = null;
        }

        return firstRelasi;
    }

    /* I.S.: firstRelasi boleh kosong
       F.S.: seluruh node relasi pada list diputus koneksinya dan mengembalikan null */
    public static NodeRelasi deleteAllRelasi(NodeRelasi firstRelasi) {
        NodeRelasi currentRelasi = firstRelasi;
        NodeRelasi deleteNode;
        while (currentRelasi != null) {
            deleteNode = currentRelasi;
            currentRelasi = currentRelasi.next;
            deleteNode.next = null;
        }
        return null;
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: semua relasi yang menunjuk lagu dengan idLagu dihapus dari seluruh pengguna */
    public static void deleteRelasiByLagu(NodePengguna headPengguna, int idLagu) {
        NodePengguna currentPengguna = headPengguna;
        while (currentPengguna != null) {
            currentPengguna.firstRelasi = deleteRelasi(currentPengguna.firstRelasi, idLagu);
            currentPengguna = currentPengguna.next;
        }
    }

    /* I.S.: pengguna sudah ada (tidak null)
       F.S.: mengembalikan jumlah lagu yang tersimpan pada playlist pengguna */
    public static int countLaguOfPengguna(NodePengguna pengguna) {
        int jumlahLagu = 0;
        NodeRelasi currentRelasi = pengguna.firstRelasi;
        while (currentRelasi != null) {
            jumlahLagu++;
            currentRelasi = currentRelasi.next;
        }
        return jumlahLagu;
    }

    /* I.S.: headPengguna boleh kosong
       F.S.: mengembalikan jumlah pengguna yang menyimpan lagu dengan idLagu tersebut */
    public static int countPenggunaOfLagu(NodePengguna headPengguna, int idLagu) {
        int jumlahPengguna = 0;
        NodePengguna currentPengguna = headPengguna;
        while (currentPengguna != null) {
            if (isRelasiExist(currentPengguna, idLagu)) {
                jumlahPengguna++;
            }
            currentPengguna = currentPengguna.next;
        }
        return jumlahPengguna;
    }
}