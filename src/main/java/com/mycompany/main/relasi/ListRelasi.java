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
 * @author syahrilfarhan
 */
public class ListRelasi {
    
    public static NodeRelasi insertSortedRelasi(NodeRelasi firstRelasi , NodeRelasi newRelasi){
        NodeRelasi currentRelasi = firstRelasi; //variable 
        NodeRelasi previousRelasi = null;
        while (currentRelasi != null && currentRelasi.lagu.idLagu < newRelasi.lagu.idLagu) {            
            previousRelasi = currentRelasi;
            currentRelasi = currentRelasi.next;
        }
        if (previousRelasi == null) {
            newRelasi.next = firstRelasi;
            return newRelasi;
        } else {
            newRelasi.next = currentRelasi;
            previousRelasi.next = newRelasi;
        }
        return firstRelasi;
    }
    
    public static NodeRelasi searchRelasi(NodeRelasi firstRelasi, int idLagu){
        NodeRelasi currentRelasi = firstRelasi;
        boolean isFound = false;
        while (currentRelasi != null && !isFound) {            
            if (currentRelasi.lagu.idLagu == idLagu) {
                isFound = true;
            } else {
                currentRelasi= currentRelasi.next;
            }
        }
        return currentRelasi;
    }
    
    public static boolean isRelasiExist(NodePengguna pengguna, int idLagu){
        return searchRelasi(pengguna.firstRelasi, idLagu) != null;
    }
    
    public static int tambahRelasi(NodePengguna headPengguna, NodeLagu headLagu, String username, int idLagu){
        int Kode;
        NodePengguna targetPengguna = ListPengguna.searchPengguna(headPengguna, username);
        NodeLagu targetLagu = ListLagu.searchLagu(headLagu, idLagu);
        if (targetPengguna == null) {
            Kode = 1;
        } else if(targetLagu == null){
            Kode = 2;
        } else if(isRelasiExist(targetPengguna, idLagu)){
            Kode = 3;
        } else{
            NodeRelasi newRelasi = new NodeRelasi(targetLagu);
            targetPengguna.firstRelasi= insertSortedRelasi(targetPengguna.firstRelasi, newRelasi);
            Kode = 0;
        }
        return Kode;
    }
    
    public static NodeRelasi deleteRelasi(NodeRelasi firstRelasi, int idLagu) {
        NodeRelasi currentRelasi = firstRelasi;
        NodeRelasi previousRelasi = null;
        boolean isFound = false;

        // Tahap 1: Cari node yang mau dihapus
        while (currentRelasi != null && !isFound) {
            if (currentRelasi.lagu.idLagu == idLagu) {
                isFound = true;  // Ketemu! Berhenti loop
            } else {
                previousRelasi = currentRelasi;  // Simpan node sebelumnya
                currentRelasi = currentRelasi.next;  // Lanjut ke node berikutnya
            }
        }

        // Tahap 2: Hapus node jika ketemu
        if (isFound) {
            if (previousRelasi == null) {
                // Node yang dihapus ada di PALING DEPAN (head)
                firstRelasi = currentRelasi.next;
            } else {
                // Node yang dihapus ada di TENGAH atau AKHIR
                previousRelasi.next = currentRelasi.next;
            }
            currentRelasi.next = null;  // Putus koneksi node yang dihapus
        }

        return firstRelasi;
    }
    
    public static NodeRelasi deleteAllRelasi(NodeRelasi firstRelasi){
        NodeRelasi currentRelasi = firstRelasi;
        NodeRelasi deleteNode;
        while (currentRelasi != null) {            
            deleteNode = currentRelasi;
            currentRelasi = currentRelasi.next;
            deleteNode.next = null;
        }
        return null;
    }
    
    public static void deleteRelasiByLagu(NodePengguna headPengguna, int idLagu){
        NodePengguna currentPengguna = headPengguna;
        while (currentPengguna != null) {            
            currentPengguna.firstRelasi = deleteRelasi(currentPengguna.firstRelasi, idLagu);
            currentPengguna = currentPengguna.next;
        }
    }
    
    public static int countLaguOfPengguna(NodePengguna pengguna){
        int jumlahLagu= 0;
        NodeRelasi currentRelasi = pengguna.firstRelasi;
        while (currentRelasi != null) {            
            jumlahLagu++;
            currentRelasi = currentRelasi.next;
        }
        return jumlahLagu;
    }
    
    public static int countPenggunaOfLagu(NodePengguna headPengguna, int idLagu){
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
