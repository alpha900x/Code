import java.util.Scanner;

public class BubbleSelectionSort
{
    static float[] salaries;
    
    public static void swap(float[] array,int i,int j){
        float temp = array[j];
        array[j] = array[i];
        array[i] = temp;
    }
    
    public static void bubbleSort(){
        for (int i = 0;i<salaries.length-1;i++){
           for (int j = 0;j<salaries.length-i-1 ;j++){
            if(salaries[j+1]<salaries[j]){
             swap(salaries,j,j+1);
         } 
        }
      }
      
      System.out.println("Sorted Salaries List");
      for (int i = 0;i<salaries.length;i++){
        System.out.println(salaries[i]); 
        }
      
      int count = 0;
      System.out.println("Top 5 highest salaries:");
      for(int i=salaries.length-1;i>=0;i--){
        System.out.print(salaries[i]+" ");
        count++;
        if (count==5)
         break;
        }
    }
    
    public static void selectionSort(){
        for (int i = 0;i<salaries.length;i++){
           for (int j = i;j<salaries.length;j++){
            if(salaries[j]<salaries[i]){
             swap(salaries,i,j);
         } 
        }
      }
      
      System.out.println("Sorted Salaries List");
      for (int i = 0;i<salaries.length;i++){
        System.out.println(salaries[i]); 
        }
      
      int count = 0;
      System.out.println("Top 5 highest salaries:");
      for(int i=salaries.length-1;i>=0;i--){
        System.out.print(salaries[i]+" ");
        count++;
        if (count==5)
         break;
        }
    }
    
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter  no. of salaries:");
     int size = sc.nextInt();
     salaries = new float[size];
     
     System.out.println("Enter salaries:");
     float salary = 0;
     for (int i = 0;i<salaries.length;i++){
        salary = sc.nextFloat();
        salaries[i]=salary;
        }
        
     System.out.println("Entered salaries are:"); 
     for (int i = 0;i<salaries.length;i++){
        System.out.println(salaries[i]); 
        }
        
     
     
     selectionSort();
     
        
    }
}