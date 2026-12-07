
import java.io.*;
import java.net.*;

class tcpchatserver {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(4000);
        System.out.println("Server Started");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        BufferedReader keyboard = new BufferedReader(
            new InputStreamReader(System.in));

        while (true) {
            String msg = in.readLine();

            if (msg.equals("end"))
                break;

            System.out.println("Client: " + msg);

            System.out.print("Server: ");
            msg = keyboard.readLine();

            out.println(msg);

            if (msg.equals("end"))
                break;
        }

        s.close();
        ss.close();
    }
}
