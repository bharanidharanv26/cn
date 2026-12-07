
import java.net.*;
import java.util.*;

class DNSClient {
    public static void main(String args[]) throws Exception {

        DatagramSocket s = new DatagramSocket();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter domain name: ");
        String name = sc.nextLine();

        byte b[] = name.getBytes();

        DatagramPacket p = new DatagramPacket(
            b, b.length, InetAddress.getByName("localhost"), 5353);

        s.send(p);

        byte r[] = new byte[100];

        DatagramPacket reply = new DatagramPacket(r, r.length);

        s.receive(reply);

        System.out.println("IP Address: " +
            new String(reply.getData(), 0, reply.getLength()));

        s.close();
    }
}
