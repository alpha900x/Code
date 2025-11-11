import java.util.Scanner;
public class LinearBinarySearch
{
    static int[] customerIDs ;
    
    public static void linearSearch(int ID){
        for(int i=0;i<customerIDs.length;i++){
         if(customerIDs[i]==ID){
            System.out.println("Customer ID "+ID+" found at index "+i);
            return;
            }  
        }
        System.out.println("Customer ID "+ID+" not found!");
    }
    
    public static void binarySearch(int ID){
        int temp = 0;
        for(int i=0;i<customerIDs.length;i++){
          for(int j=i+1;j<customerIDs.length;j++){
            if(customerIDs[j]<customerIDs[i]){
            temp = customerIDs[i];
            customerIDs[i] = customerIDs[j];
            customerIDs[j] = temp;
             }
           }  
        }
        
        int low = 0;
        int high = customerIDs.length-1;
        
        while(low<=high){
         int mid = (high+low)/2;   
         if(customerIDs[mid]==ID){
              System.out.println("Customer ID "+ID+" found at index "+mid);
              return;
            }
         else if(customerIDs[mid]<ID){
            low = mid+1;
            }  
         else if(customerIDs[mid]>ID){
            high=mid-1;
            }   
        }
        
        System.out.println("Customer ID "+ID+" not found!");
    }
    
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter number of Customer IDs:");
     int size = sc.nextInt();
     customerIDs = new int[size];
     System.out.println();
     System.out.println("Enter Customer IDs:");
     for(int i = 0;i<customerIDs.length;i++){
        int IDs = sc.nextInt();
        customerIDs[i] = IDs;
        }
     
     while(true){
     System.out.println("Enter choice for search type:");
     System.out.println("1.) Linear Search");
     System.out.println("2.) Binary Search");
     System.out.println("3.) Exit");
     int choice = sc.nextInt();
     switch(choice){
         case 1:
             System.out.print("Enter ID to search:");
             int ID = sc.nextInt();
             linearSearch(ID);
             break;
         case 2:
             System.out.print("Enter ID to search:");
             ID = sc.nextInt();
             binarySearch(ID);
             break;
         case 3:
             System.out.print("Exiting...");
             return;
         default:
             System.out.println("Enter valid choice");
             break;
        }
      } 
    }
}