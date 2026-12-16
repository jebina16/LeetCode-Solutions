import java.io.*;
import java.net.*;
public class Traceout{
    public static void main(String[]args)throws Exception{
    String str;
    System.out.print("Enter the host name or ip address:");
    BufferedReader buff1=new BufferedReader(new InputStreamReader(System.in));
    String ip=buff1.readLine();
    Runtime h=Runtime.getRuntime();
    Process p=h.exec("tracert "+ip);
    InputStream in=p. getInputStream();
    BufferedReader buff2=new BufferedReader(new InputStreamReader(in));
    while((str=buff2.readLine())!=null){
        System.out.println(" "+str);
       }

    }
}