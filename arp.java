
import java.util.*;

class arp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ip = {
            "192.168.1.1",
            "192.168.1.2",
            "192.168.1.3"
        };

        String[] mac = {
            "AA:BB:CC:DD:EE:01",
            "AA:BB:CC:DD:EE:02",
            "AA:BB:CC:DD:EE:03"
        };

        System.out.print("Enter IP Address: ");
        String searchIP = sc.next();

        boolean found = false;

        for (int i = 0; i < ip.length; i++) {
            if (ip[i].equals(searchIP)) {
                System.out.println("MAC Address: " + mac[i]);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("IP Address not found");

        sc.close();
    }
}