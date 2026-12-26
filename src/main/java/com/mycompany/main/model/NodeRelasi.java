/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.model;

/**
 *
 * @author syahrilfarhan
 */
public class NodeRelasi {
    public NodeLagu lagu;
    public NodeRelasi next;

    public NodeRelasi(NodeLagu lagu) {
        this.lagu = lagu;
        this.next  = null;
    }
}
