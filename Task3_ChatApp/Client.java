import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);
        System.out.println("✅ Connected to server.");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        String msg;

        while (true) {
            System.out.print("You: ");
            out.println(console.readLine());

            msg = in.readLine();
            if (msg == null || msg.equalsIgnoreCase("exit")) break;
            System.out.println("Server: " + msg);
        }

        socket.close();
    }
}
