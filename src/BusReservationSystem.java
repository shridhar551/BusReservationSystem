import java.util.*;
public class BusReservationSystem{
 static String[] names=new String[31];
 static int[] ages=new int[31];
 static boolean[] booked=new boolean[31];
 public static void main(String[]a){
 Scanner sc=new Scanner(System.in);
 while(true){
 System.out.println("1.View Buses\n2.Book Seat\n3.Cancel Ticket\n4.Seat Availability\n5.Passenger Details\n6.Exit");
 int c=sc.nextInt(); sc.nextLine();
 switch(c){
 case 1:System.out.println("101 Pune->Mumbai\n102 Pune->Nashik\n103 Pune->Kolhapur");break;
 case 2:
 System.out.print("Bus No:");int b=sc.nextInt();sc.nextLine();
 System.out.print("Name:");String n=sc.nextLine();
 System.out.print("Age:");int age=sc.nextInt();
 System.out.print("Seat(1-30):");int s=sc.nextInt();
 if(s<1||s>30||booked[s]) System.out.println("Unavailable");
 else{booked[s]=true;names[s]=n;ages[s]=age;System.out.println("Booked on bus "+b);}
 break;
 case 3:System.out.print("Seat:");int x=sc.nextInt();booked[x]=false;names[x]=null;ages[x]=0;System.out.println("Cancelled");break;
 case 4:for(int i=1;i<=30;i++) if(!booked[i]) System.out.print(i+" ");System.out.println();break;
 case 5:for(int i=1;i<=30;i++) if(booked[i]) System.out.println("Seat "+i+" "+names[i]+" Age:"+ages[i]);break;
 default:return;
 }}}
}