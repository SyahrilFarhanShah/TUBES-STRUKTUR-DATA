/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.model;

/**
 *
 * @author Bahay
 */
public class NodeRelasi {
    public NodeLagu lagu;
    public NodeRelasi next;

    /* I.S.: lagu sudah teralokasi
       F.S.: objek NodeRelasi terbentuk menunjuk ke lagu dan next bernilai null */
    public NodeRelasi(NodeLagu lagu) {
        this.lagu = lagu;
        this.next = null;
    }
}