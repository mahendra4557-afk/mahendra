import java.util.*;
import java.security.*;
public class Solution{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        MessageDigest md=MessageDigest.getInstance("SHA-256");
        md.update(s.getBytes());
        byte[] d=md.digest();
        for(byte b:d) System.out.printf("%02x",b);
    }
}
