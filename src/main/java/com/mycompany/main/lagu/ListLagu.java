/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.lagu;

import com.mycompany.main.model.NodeLagu;

/**
 *
 * @author syahrilfarhan
 */
public class ListLagu {

    public static NodeLagu insertFirstLagu(NodeLagu headLagu, NodeLagu newLagu) {
        newLagu.next = headLagu;
        headLagu = newLagu;
        return headLagu;
    }

    public static NodeLagu searchLagu(NodeLagu headLagu, int idLagu) {
        NodeLagu currentLagu = headLagu;
        boolean isFound = false;
        while (currentLagu != null && !isFound) {
            if (currentLagu.idLagu == idLagu) {
                isFound = true;
            } else {
                currentLagu = currentLagu.next;
            }
        }
        return currentLagu;
    }

    public static NodeLagu deleteLagu(NodeLagu headLagu, int idLagu) {
        NodeLagu currentLagu = headLagu;
        NodeLagu previousLagu = null;
        boolean isFound = false;
        while (currentLagu != null && !isFound) {
            if (currentLagu.idLagu == idLagu) {
                isFound = true;
            } else {
                previousLagu = currentLagu;
                currentLagu = currentLagu.next;
            }
        }
        if (isFound) {
            if (isFound) {
                headLagu = currentLagu.next;
            } else {
                previousLagu.next = currentLagu.next;
            }
            currentLagu.next = null;
        }
        return headLagu;
    }

}
