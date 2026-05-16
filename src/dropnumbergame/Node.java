/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dropnumbergame;

/**
 *
 * @author nagihan_imamoğlu
 */
public class Node <T> {
    
    T data;
    int row;
    int col;
    
    Node <T> right;
    Node <T> up;
    
    public Node(T data, int row, int col){
        
        this.data = data;
        this.row = row;
        this.col = col;
        
        this.right = null;
        this.up = null;
    }    
}
