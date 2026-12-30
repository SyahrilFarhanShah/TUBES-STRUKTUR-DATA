/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.model;

/**
 *
 * @author Bahay
 */
public class NodeKatalog {
    public int idLagu;
    public int jumlahDiputar;
    public NodeKatalog left;
    public NodeKatalog right;

    /* I.S.: -
       F.S.: objek NodeKatalog terbentuk dengan idLagu sesuai parameter,
             jumlahDiputar = 0, serta left dan right bernilai null */
    public NodeKatalog(int idLagu) {
        this.idLagu = idLagu;
        this.jumlahDiputar = 0;
        this.left = null;
        this.right = null;
    }
}