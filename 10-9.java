import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter no.:");
    int no=sc.nextInt();
    int a=1;
    int ar[] [] []=new int [no] [no] [no];
    for(int i=0;i<no;i++)
    {
      System.out.println("Matrix :"+i);
      for(int j=0;j<no;j++){
        for(int k=0;k<no;k++){
            ar[i][j][k]=a++;
            System.out.print(ar[i][j][k]+" ");
        }
        System.out.println();
      }
      System.out.println();
    } 
  }
}
