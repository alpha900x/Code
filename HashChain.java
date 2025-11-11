import java.util.Scanner;
class Node{
    //Node construct
    int key;
    String value;
    Node next;
    
    Node( int key, String value){
        this.key=key;
        this.value=value;
        this.next=null;
    }
}

class HashTable{
    //formation of hash tabel with Node array
    final int size = 10;
    Node[] table = new Node[size];
    
    private int hashFunction(int key){
        return key%size;
    }
    
    public void insert(int key, String value){
        int index = hashFunction(key);
        Node newNode=new Node(key, value);
        
        //if index empty
        if (table[index]==null){
         table[index] = newNode;
         System.out.println("Inserted Node("+key+" ,"+value+") inserted at index "+index);
         return;
        }
        
        //if collision occurs
        Node temp = table[index];
        Node prev = null;
        while(temp!=null){
         // check for existing key
         if(temp.key == key){
            //value same (duplicate entry)
            if(temp.value.equals(value)){
              System.out.println("Duplicate entry! Key "+key+" with value "+value+ "already exists.");
              return;
             }
            //value different
            else{
              temp.value = value;
              System.out.println(" Key "+key+" already exists .Value updated to "+value+".");
              return;
             }
            }
         prev = temp;
         temp = temp.next;
        }
        prev.next = newNode;
        System.out.println("Inserted Node("+key+" ,"+value+") inserted at index "+index+" after collision");
    }
    
    public void search(int key){
        int index = hashFunction(key);
         
        Node temp = table[index];
        
        while(temp!=null){
         // check for key
         if(temp.key == key){
            System.out.println("Key found at index "+index+" with value "+temp.value);
            return;
            }
         temp = temp.next;
        }
        
        System.out.println("Key not found.");
    }
    
    public void delete(int key){
         int index = hashFunction(key);
        Node temp = table[index];
        Node prev = null;
        
         while(temp!=null){
         // check for key
         if(temp.key == key){
            //deletion in the beginning
            if(prev == null){
              table[index] = temp.next;
             }
            //deletion in the middle or end
            else{
              prev.next = temp.next;
              temp.next = null;
             }
            System.out.println("Key "+key+" deleted at index "+index+".");
            return;
            }
         prev = temp;
         temp = temp.next;
        }
        
        //if key not found
        System.out.println("Key not found.");
    }
    
    public void display(){
        System.out.println("Hash Table:");
        for(int i = 0;i<10;i++){
         System.out.print(i+ " : ");
         Node temp = table[i];
         
         if(temp==null){
            System.out.println("Empty");
            }
         else{
            while(temp!=null){
             System.out.print("["+temp.key+","+temp.value+"] -> ");   
             temp = temp.next;
             }
             System.out.println("null"); 
            }
            
        }
    }
}

public class HashChain
{
    public static void main(String[] args){
       HashTable ht = new HashTable();
       Scanner sc = new Scanner(System.in);
       int key;
       String value;
       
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
                System.out.println("Enter a value:");
                value = sc.next();
                ht.insert(key,value);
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