
import java.io.*;
import java.net.*;

class tcpchatclient {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("localhost", 4000);
        System.out.println("Connected to Server");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in));

        while (true) {
            System.out.print("Client: ");
            String msg = keyboard.readLine();

            out.println(msg);

            if (msg.equals("end"))
                break;

            msg = in.readLine();

            if (msg == null || msg.equals("end"))
                break;

            System.out.println("Server: " + msg);
        }

        s.close();
    }
}
