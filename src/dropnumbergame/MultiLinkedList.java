/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dropnumbergame;

/**
 *
 * @author nagihan_imamoğlu
 */
public class MultiLinkedList <T> {
    
    Node <T> head;    
    
    void insert(int col, T data){
        
        Node <T> newNode = new Node<>(data, -1, col);
        
        if(head == null){
            newNode.row = 6;
            head = newNode;
            return;
        }
       
        Node <T> temp = head;
        Node <T> lastInCol = null;
        Node <T> prevCol = null;
           
        while(temp != null && temp.col <= col){            
            if(temp.col == col){
                    lastInCol = temp;
            
            }
            if(temp.col < col){
                prevCol = temp;
            }
            
            temp = temp.right;
        }

        if(lastInCol != null){    
            while(lastInCol.up != null){
                lastInCol = lastInCol.up;
            }
            
            if(lastInCol.data.equals(data)){               
                lastInCol.data = (T)(Integer)(((Integer)lastInCol.data)*2);
                Merge(col);
            }else{
                newNode.row = lastInCol.row - 1;
                lastInCol.up = newNode;
            }
        }else{
            newNode.row = 6;
            
            if(prevCol != null){
                newNode.right = prevCol.right;
                prevCol.right = newNode;               
            }
        }
    }
    
    void removeNode(int col, Node <T> node){
        
        if(head == null || node == null){
            return;
        }
        
        Node <T> currentCol = head;
        Node <T> prevCol = null;
        
        while(currentCol != null && currentCol.col != col){
            prevCol = currentCol;
            currentCol = currentCol.right;      
        }
        
        if(currentCol == null){
            return;
        }
        
        if(currentCol == node){
            Node <T> nextUp = node.up;
            Node <T> nextRight = node.right;
            
            if(nextUp != null){
                nextUp.right = nextRight;
            }
            
            if(head == node){
                head = (nextUp != null) ? nextUp : nextRight;
            }else if(prevCol != null){
                prevCol.right = (nextUp != null) ? nextUp : nextRight;
            }
        }else{
            Node <T> rowTemp = currentCol;
            while(rowTemp != null && rowTemp.up != node){
                rowTemp = rowTemp.up;
            }
            
            if(rowTemp != null){
                rowTemp.up = node.up;
            }
        }    
    }
    
    void Merge(int col){
        
        Node <T> current = head;
        
        while(current != null && current.col != col){
            current = current.right;
        }
        
        if(current == null){
            return;
        }
        
        Node <T> temp = current;
        while(temp != null && temp.up != null){
            if(temp.data.equals(temp.up.data)){               
                temp.up.data = (T) (Integer) ((Integer) temp.up.data * 2);
                removeNode(col,temp);
                updateRows(col);
                Merge(col);
                return;
            }
            temp = temp.up;
        } 
    }
    
    void updateRows(int col){
        Node <T> current = findColumnBottom(col);
        int currentRow = 6;
        while(current != null){
            current.row = currentRow;
            currentRow--;
            current = current.up;
        }
    }
    
    public Node <T> findColumnBottom(int col){
        
        if(head == null){
            return null;
        }
        
        Node <T> temp = head;
        while(temp != null && temp.col != col){
            temp = temp.right;
        }
        return temp;
    }
    
    public Node <T> findNode(int r, int c){
        
        if(head == null){
            return null;
        }
        
        Node <T> currentColumn = head;
        
        while(currentColumn != null){
            if(currentColumn.col == c){
                Node <T> currentRow = currentColumn;
                while(currentRow != null){
                    if(currentRow.row == r){
                        return currentRow;    
                    }
                    currentRow = currentRow.up;
                }
            }
            currentColumn = currentColumn.right;
        }
        return null;
    }
    
    boolean isGameOver(){
        
        for(int c = 0; c <= 4; c++){
            if(findNode(0,c) != null){
                return true;
            }
        }
        return false;
    }
    
    void print(){
        
        System.out.println("         C0    C1      C2     C3     C4 ");
        System.out.println("         __    __      __     __     __ ");
        for(int r = 0; r <= 6; r++){
            System.out.print("S" + r + " |");
            for(int c = 0; c <= 4; c++){
                Node <T> node = findNode(r,c);
                if(node != null){
                    System.out.printf("%6s ", node.data);
                }else{
                    System.out.print("      .");
                }
            }
            System.out.println();
        }
    }    
}
