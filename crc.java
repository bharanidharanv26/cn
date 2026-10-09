import java.util.*;

class CRC {
    static String crc(String s, String key) {
        char[] a = s.toCharArray();
        int n = a.length - key.length() + 1;

        for (int i = 0; i < n; i++) {
            if (a[i] == '1') {
                for (int j = 0; j < key.length(); j++) {
                    if (a[i + j] == key.charAt(j))
                        a[i + j] = '0';
                    else
                        a[i + j] = '1';
                }
            }
        }

        String r = "";
        for (int i = n; i < a.length; i++)
            r += a[i];

        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data: ");
        String data = sc.next();

        System.out.print("Enter key: ");
        String key = sc.next();

        String code = data + "0".repeat(key.length() - 1);
        String rem = crc(code, key);
        String sent = data + rem;

        System.out.println("\n--- Transmitter End ---");
        System.out.println("CRC: " + rem);
        System.out.println("Transmitted Data: " + sent);

        System.out.println("\n--- Receiver End ---");
        System.out.print("Enter received data: ");
        String received = sc.next();

        String check = crc(received, key);

        if (check.contains("1"))
            System.out.println("Error detected");
        else
            System.out.println("No error detected");

        sc.close();
    }
}