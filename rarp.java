import java.util.Scanner;

public class rarp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] ip = {
            "192.168.1.1",
            "192.168.1.2",
            "192.168.1.3"};
        String[] mac = {
            "AA:BB:CC:DD:EE:01",
            "AA:BB:CC:DD:EE:02",
            "AA:BB:CC:DD:EE:03"};
        System.out.print("Enter MAC Address: ");
        String searchMAC = sc.next();
        for (int i = 0; i < mac.length; i++) {
            if (mac[i].equals(searchMAC)) {
                System.out.println("IP Address : " + ip[i]);
                break;}}
        sc.close();}}