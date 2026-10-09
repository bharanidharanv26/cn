import java.util.Scanner;

public class arp {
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
        System.out.print("Enter IP Address: ");
        String searchIP = sc.next();
        for (int i = 0; i < ip.length; i++) {
            if (ip[i].equals(searchIP)) {
                System.out.println("Mac Address : " + mac[i]);
                break;}}
        sc.close();}}