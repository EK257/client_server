import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        System.out.println("Сервер запущен, ожидание подключения...");

        try (ServerSocket serverSocket = new ServerSocket(8080);
             Socket client = serverSocket.accept();
             InputStream in = client.getInputStream();
             OutputStream out = client.getOutputStream()) {

            System.out.println("Клиент подключен: " + client.getInetAddress());

            int number;
            while ((number = in.read()) != -1) {
                System.out.println("Сервер получил: " + number);

                int num2 = number - 2;
                out.write(num2);
                out.flush();

                System.out.println("Сервер отправил: " + num2);

                if (num2 <= 0) {
                    System.out.println("Сервер завершает обмен");
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
