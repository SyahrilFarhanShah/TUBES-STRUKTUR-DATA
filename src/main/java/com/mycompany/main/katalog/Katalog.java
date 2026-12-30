/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.katalog;

import com.mycompany.main.model.NodeKatalog;

/**
 *
 * @author Bahay
 */
public class Katalog {

    /* I.S.: rootKatalog boleh kosong
       F.S.: node baru dengan idLagu disisipkan ke BST sesuai aturan BST (diabaikan jika duplikat),
             mengembalikan rootKatalog terbaru */
    public static NodeKatalog insertKatalog(NodeKatalog rootKatalog, int idLagu) {
        if (rootKatalog == null) {
            rootKatalog = new NodeKatalog(idLagu);
        } else if (idLagu < rootKatalog.idLagu) {
            rootKatalog.left = insertKatalog(rootKatalog.left, idLagu);
        } else if (idLagu > rootKatalog.idLagu) {
            rootKatalog.right = insertKatalog(rootKatalog.right, idLagu);
        }
        return rootKatalog;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: mengembalikan node BST dengan idLagu yang dicari, atau null jika tidak ditemukan */
    public static NodeKatalog searchKatalog(NodeKatalog rootKatalog, int idLagu) {
        NodeKatalog result = null;
        if (rootKatalog != null) {
            if (idLagu == rootKatalog.idLagu) {
                result = rootKatalog;
            } else if (idLagu < rootKatalog.idLagu) {
                result = searchKatalog(rootKatalog.left, idLagu);
            } else {
                result = searchKatalog(rootKatalog.right, idLagu);
            }
        }
        return result;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: mengembalikan node dengan idLagu terkecil, atau null jika pohon kosong */
    public static NodeKatalog findMinKatalog(NodeKatalog rootKatalog) {
        NodeKatalog currentKatalog = rootKatalog;
        while (currentKatalog != null && currentKatalog.left != null) {
            currentKatalog = currentKatalog.left;
        }
        return currentKatalog;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: mengembalikan node dengan idLagu terbesar, atau null jika pohon kosong */
    public static NodeKatalog findMaxKatalog(NodeKatalog rootKatalog) {
        NodeKatalog currentKatalog = rootKatalog;
        while (currentKatalog != null && currentKatalog.right != null) {
            currentKatalog = currentKatalog.right;
        }
        return currentKatalog;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: mengembalikan tinggi pohon BST (0 jika kosong, 1 jika hanya terdiri dari root) */
    public static int hitungTinggi(NodeKatalog rootKatalog) {
        int tinggi = 0;
        if (rootKatalog != null) {
            int tinggiKiri = hitungTinggi(rootKatalog.left);
            int tinggiKanan = hitungTinggi(rootKatalog.right);
            if (tinggiKiri > tinggiKanan) {
                tinggi = 1 + tinggiKiri;
            } else {
                tinggi = 1 + tinggiKanan;
            }
        }
        return tinggi;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: mengembalikan jumlah seluruh node di dalam BST */
    public static int hitungJumlahNode(NodeKatalog rootKatalog) {
        int jumlah = 0;
        if (rootKatalog != null) {
            jumlah = 1 + hitungJumlahNode(rootKatalog.left) + hitungJumlahNode(rootKatalog.right);
        }
        return jumlah;
    }

    /* I.S.: rootKatalog boleh kosong
       F.S.: node dengan idLagu dihapus dari BST (menangani kasus daun, 1 anak, dan 2 anak),
             mengembalikan rootKatalog terbaru */
    public static NodeKatalog deleteKatalog(NodeKatalog rootKatalog, int idLagu) {
        NodeKatalog successor;
        if (rootKatalog != null) {
            if (idLagu < rootKatalog.idLagu) {
                rootKatalog.left = deleteKatalog(rootKatalog.left, idLagu);
            } else if (idLagu > rootKatalog.idLagu) {
                rootKatalog.right = deleteKatalog(rootKatalog.right, idLagu);
            } else {
                if (rootKatalog.left == null) {
                    rootKatalog = rootKatalog.right;
                } else if (rootKatalog.right == null) {
                    rootKatalog = rootKatalog.left;
                } else {
                    successor = findMinKatalog(rootKatalog.right);
                    rootKatalog.idLagu = successor.idLagu;
                    rootKatalog.jumlahDiputar = successor.jumlahDiputar;
                    rootKatalog.right = deleteKatalog(rootKatalog.right, successor.idLagu);
                }
            }
        }
        return rootKatalog;
    }
}