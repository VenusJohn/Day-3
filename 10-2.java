import java.util.*;
class Main{
  public static void main(String args[]){
   {
Scanner sc=new Scanner(System.in);
System.out.print("Enter No: ");
int no=sc.nextInt();
for(int i = 1 ;i<=no;i++) // outer for
{
for(int j = 1; j<=no;j++) // inner for
{
if(i== j || (i+j)==no+1)
System.out.print("* ");
else
System.out.print(" ");
} // j++
System.out.println();
} // i++
}
}
}