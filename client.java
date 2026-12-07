
import java.net.*;
import java.io.*;

class client {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("localhost", 4000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        out.println("Hello Server");

        String msg = in.readLine();

        System.out.println("Echo from Server: " + msg);

        s.close();
    }
}
