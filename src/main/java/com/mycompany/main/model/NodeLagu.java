/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.model;

/**
 *
 * @author syahrilfarhan
 */
public class NodeLagu {
    public int idLagu;
    public String judul;
    public String penyanyi;
    public String genre;
    public int durasi;
    public NodeLagu next;

    public NodeLagu(int idLagu, String judul, String penyanyi, String genre, int durasi) {
        this.idLagu = idLagu;
        this.judul = judul;
        this.penyanyi = penyanyi;
        this.genre = genre;
        this.durasi = durasi;
        this.next = null;
    }
}
