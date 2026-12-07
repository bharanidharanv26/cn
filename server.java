
import java.net.*;
import java.io.*;

class server {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(4000);
        System.out.println("Server Started");

        Socket s = ss.accept();
        System.out.println("Client Connected");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String msg = in.readLine();

        System.out.println("Client Message: " + msg);

        out.println(msg);

        s.close();
        ss.close();
    }
}
