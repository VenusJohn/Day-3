import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter no.:");
    int no=sc.nextInt();
    int a=10;
    int x;
    int ar1[] [] []=new int [no] [no] [no];
    int ar2[] [] []=new int [no] [no] [no];
    int ar3[] [] []=new int [no] [no] [no];
    for(int i=0;i<no;i++)
    {
      System.out.println("Matrix :"+i);
      for(int j=0;j<no;j++){
        for(int k=0;k<no;k++){
           ar1[i][j][k]=a;
            ar2[i][j][k]= ar1[i][j][k];
             ar3[i][j][k]= ar2[i][j][k]+ ar1[i][j][k];
            System.out.print( ar3[i][j][k]+" ");
            a=a+10;
        }
        System.out.println();
      }
      System.out.println();
    } 
  }
}
