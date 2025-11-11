import java.util.Scanner;
class Queue{
    int[] array;
    int front,rear;
    
    Queue(int size){
        array = new int[size];
        front = 0;
        rear = -1;
    }
    
    boolean isEmpty(){
        return (front>rear);
    }
    
    void enqueue(int x){
        array[++rear]=x;
    }
    
    int dequeue(){
        return array[front++];
    }
}

public class Graph{
    static char[] locations = {'A','B','C','D','E'};
    
    static int[][] adjMatrix = {
     {0,1,1,0,0},
     {1,0,0,1,1},
     {1,0,0,0,0},
     {0,1,0,0,0},
     {0,1,0,0,0}
    };
    static boolean[] visited = new boolean[locations.length];
    static void DFS(int node){
        visited[node] = true;
        System.out.print(locations[node]+" ");
        for(int i = 0 ; i<locations.length;i++)
        {
         if(adjMatrix[node][i]==1 && !visited[i]){
            DFS(i);
            }
        }
    }
    
    static int[][] adjList = {{1,2},{3,4},{0},{1},{1}};
    
    static void BFS(int start){
        Queue q = new Queue(100);
        visited[start]=true;
        q.enqueue(start);
        
        while(!q.isEmpty()){
          int node = q.dequeue();
          System.out.print(locations[node]+" ");
          for(int i = 0;i<adjList[node].length;i++){
            int neighbour = adjList[node][i];
            if(!visited[neighbour]){
                visited[neighbour] = true;
                q.enqueue(neighbour);
             }   
          }  
        }
        
    }
    
    static void clear(){
    for(int i=0;i<visited.length;i++){
       visited[i]=false;
     } 
    }
    
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Graph Traversal");
      System.out.println("1. DFS");
      System.out.println("2. BFS");
      System.out.print("Enter you choice: ");
      int choice = sc.nextInt();
          
      switch(choice){
          case 1:
              clear();
              System.out.println("DFS starting from node A: ");
              DFS(0);
              break;
          case 2:
              clear();
              System.out.println("BFS starting from node A: ");
              BFS(0);
              break;
          default:
              System.out.println("Enter valid choice!");       
        }
      
  }
}

