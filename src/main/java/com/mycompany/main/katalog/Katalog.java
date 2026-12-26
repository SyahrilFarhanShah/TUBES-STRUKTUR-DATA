/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.katalog;

import com.mycompany.main.model.NodeKatalog;

/**
 *
 * @author syahrilfarhan
 */
public class Katalog {
    public static NodeKatalog insertKatalog(NodeKatalog rootKatalog, int idLagu){
        if (rootKatalog== null) {
            rootKatalog = new NodeKatalog(idLagu);
        } else if(idLagu < rootKatalog.idLagu) {
            rootKatalog.left = insertKatalog(rootKatalog.left, idLagu);
        }else if(idLagu > rootKatalog.idLagu){
            rootKatalog.right = insertKatalog(rootKatalog.right, idLagu);
        }
        return rootKatalog;
    }
    
    public static NodeKatalog searchKatalog(NodeKatalog rootKatalog, int idLagu){
        NodeKatalog result = null;
        if (rootKatalog != null) {
            if (idLagu == rootKatalog.idLagu) {
                result = rootKatalog;
            } else if(idLagu < rootKatalog.idLagu) {
                result = searchKatalog(rootKatalog.left, idLagu);
            } else{
                result = searchKatalog(rootKatalog.right, idLagu);
            }
        } 
        return result;
    }
    
    public static NodeKatalog findMinKatalog(NodeKatalog rootKatalog){
        NodeKatalog currentKatalog = rootKatalog;
        while (currentKatalog != null && currentKatalog.left != null) {            
            currentKatalog = currentKatalog.left;
        }
        return currentKatalog;
    }
    
    public static NodeKatalog deleteKatalog (NodeKatalog rootKatalog, int idLagu){
        NodeKatalog successor;
        if (rootKatalog != null) {
            if (idLagu < rootKatalog.idLagu) {
                rootKatalog.left = deleteKatalog(rootKatalog.left, idLagu);
            } else if(idLagu > rootKatalog.idLagu){
                rootKatalog.right = deleteKatalog(rootKatalog.right, idLagu);
            }else{
                if(rootKatalog.left == null){
                    rootKatalog = rootKatalog.right;
                }else if(rootKatalog.right == null){
                    rootKatalog = rootKatalog.left;
                }else{
                    successor = findMinKatalog(rootKatalog.right);
                    rootKatalog.idLagu = successor.idLagu;
                    rootKatalog.jumlahDiputar= successor.jumlahDiputar;
                    rootKatalog.right = deleteKatalog(rootKatalog.right, idLagu);
                }
            }
        }
        return rootKatalog;
    }  
}
