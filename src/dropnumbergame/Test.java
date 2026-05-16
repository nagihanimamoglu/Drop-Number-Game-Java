/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dropnumbergame;

/**
 *
 * @author nagihan_imamoğlu
 */
public class Test {
    
    public static void main(String[] args){
        
        MultiLinkedList <Integer> liste = new MultiLinkedList<>();
        
        int columns[] ={0,3,1,2,4,1,4,0,0,1,2,2,3,1,2,0,4,2,1,3,3,3,3,1,2,2,2,2,2,1,1};
        int values[] = {2,2,4,2,4,2,4,8,8,32,2,64,16,64,32,16,16,32,64,8,4,2,2,2,64,32,16,8,8,4,8};
        
        for(int i = 0; i < columns.length; i++){
            System.out.println("\n---STEP " + (i + 1) + ": COLUMN " + columns[i] + " -> NUMBER " + values[i] + " ---\n");
            
            liste.insert(columns[i], values[i]);
            
            liste.print();
        }
        
        if(liste.isGameOver()){
            System.out.println("\nGAME OVER");
        }
    }   
}
