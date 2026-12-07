
import java.net.*;

class DNSServer {
    public static void main(String args[]) throws Exception {

        DatagramSocket s = new DatagramSocket(5353);

        System.out.println("Server Started");

        while (true) {
            byte b[] = new byte[100];

            DatagramPacket p = new DatagramPacket(b, b.length);
            s.receive(p);

            String name = new String(p.getData(), 0, p.getLength());
            String ip = "Not Found";

            if (name.equals("google.com"))
                ip = "142.250.190.78";
            else if (name.equals("yahoo.com"))
                ip = "98.137.11.163";
            else if (name.equals("facebook.com"))
                ip = "157.240.22.35";

            byte r[] = ip.getBytes();

            DatagramPacket reply = new DatagramPacket(
                r, r.length, p.getAddress(), p.getPort());

            s.send(reply);

            System.out.println(name + " : " + ip);
        }
    }
}
