
import java.net.*;
import java.io.*;

class HTTPClient {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("example.com", 80);

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        out.println("GET / HTTP/1.1");
        out.println("Host: example.com");
        out.println("Connection: close");
        out.println();

        String line;

        while ((line = in.readLine()) != null) {
            System.out.println(line);
        }

        s.close();
    }
}
