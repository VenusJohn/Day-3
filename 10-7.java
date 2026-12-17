import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int no=sc.nextInt();
    int a=1;
    int ar[] []=new int [no] [no];
    for(int i=0;i<no;i++)
    {
      for(int j=0;j<no;j++){
        ar[i][j]=a++;
        System.out.print(ar[i][j]+" ");
      }
      System.out.println();
    } 
  }
}
