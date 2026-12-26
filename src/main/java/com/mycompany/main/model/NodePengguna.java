/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.model;

/**
 *
 * @author syahrilfarhan
 */
public class NodePengguna {
    public String username;
    public String nama;
    public String tipeAkun;
    public NodePengguna next;
    public NodeRelasi firstRelasi;

    public NodePengguna(String username, String nama, String tipeAkun) {
        this.username = username;
        this.nama = nama;
        this.tipeAkun = tipeAkun;
        this.next = null;
        this.firstRelasi = null;
    }
}
