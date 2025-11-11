import java.util.Scanner;
import java.util.Arrays;
class HashTable{
    //formation of hash table with Node array
    int size ;
    int[] table ;
    public HashTable(int size){
    this.size=size;
    table = new int[size];
    Arrays.fill(table,-1);
    }
    
    private int hashFunction(int key){
        return key%size;
    }
    
    public void insert(int key){
        int index = hashFunction(key);
        if (table[index]==-1){
         table[index]=key;
        }
        else{
         int start = index;
          do{
            index = (index +1)%size;
            }
          while(table[index]!=-1 && index!=start); 
         
          if(table[index]==-1){
            table[index]=key;
            }
          else{
            System.out.println("Hash Table Full!");
            }   
            
        }
    }
    
    public void search(int key){
        int index = hashFunction(key);
        if (table[index]==key){
         System.out.println("Key found at index "+index);
        }
        
         else{
         int start = index;
          do{
            index = (index +1)%size;
            }
          while(table[index]!=key && index!=start); 
         
          if(table[index]==key){
            System.out.println("Key found at index "+index);;
            }
          else{
            System.out.println("Key not found!");
            }   
            
        }
        
    }
    
    public void delete(int key){
         int index = hashFunction(key);
        if (table[index]==key){
         table[index]=-1;   
         System.out.println("Key "+key+" deleted at index "+index);
        }
        
         else{
         int start = index;
          do{
            index = (index +1)%size;
            }
          while(table[index]!=key && index!=start); 
         
          if(table[index]==key){
            table[index]=-1;    
            System.out.println("Key "+key+" deleted at index "+index);;
            }
          else{
            System.out.println("Key not found!");
            }   
            
        }
    }
    
    public void display(){
        System.out.println("---Hash Table---");
        System.out.println("| index |  key |");
        System.out.println("---------------");
        for(int i =0; i < size; i++)
        {
        System.out.print("|   "+i+"  |");
        if(table[i]==-1){
        System.out.println("|Empty |");
        }
        else{
         System.out.println("|  "+table[i]+"  |");
        }
        }
    }
}

public class HashProb
{
    public static void main(String[] args){
       HashTable ht = new HashTable(10);
       Scanner sc = new Scanner(System.in);
       int key;
       
       
       while(true){
        System.out.println("\n----Hash Table Menu----");   
         System.out.println("1. Insert");  
           System.out.println("2. Search");   
             System.out.println("3. Delete");   
               System.out.println("4. Display"); 
                 System.out.println("5. Exit");
                   System.out.print("Enter a choice:");   
        int choice =   sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter a key:");
                key = sc.nextInt();
                ht.insert(key);
                break;
            case 2:   
                System.out.println("Enter a key to search:");
                key = sc.nextInt();
                ht.search(key);
                break;
            case 3:  
                System.out.println("Enter a key to delete:");
                key = sc.nextInt();
                ht.delete(key);
                break;
            case 4:
                ht.display();
                break;
            case 5:
                System.out.println("Exiting...");
                return;
            default:
                System.out.println("Invalid Choice!");

         }
        
        }
    }
}