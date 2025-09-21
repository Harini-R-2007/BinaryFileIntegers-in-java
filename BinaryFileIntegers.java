import java.io.*;
import java.util.Scanner;
public class BinaryFileIntegers{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
String filename="numbers.dat";
try(DataOutputStream dos=new DataOutputStream(new FileOutputStream(filename))){
System.out.print("enter no.of.integers:");
int n=sc.nextInt();
System.out.println("enter"+n+"integers:");
for(int i=0;i<n;i++){
int num=sc.nextInt();
dos.writeInt(num);
}
System.out.println("integers writtento filr succesfully:");
}
catch(IOException e){
System.out.println("eeror writingto file:"+e.getMessage());
}
try (DataInputStream dis=new DataInputStream(new FileInputStream(filename))){
System.out.println("\nIntegers read from file:");
while(dis.available()>0){
int num=dis.readInt();
System.out.print(num+"");
}
}catch(IOException e){
System.out.println("error reading from file:"+e.getMessage());
}
sc.close();
}
}
