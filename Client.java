import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream in = socket.getInputStream();
             OutputStream out = socket.getOutputStream();
             Scanner scanner = new Scanner(System.in)) {

            System.out.print("Введите число: ");
            int number = scanner.nextInt();

            out.write(number);
            out.flush();
            System.out.println("Клиент отправил: " + number);

            while (true) {
                int x = in.read();
                if (x == -1) {
                    System.out.println("Соединение завершено сервером");
                    break;
                }

                System.out.println("Клиент получил: " + x);

                if (x <= 0) {
                    System.out.println("Клиент прекращает обмен данными");
                    break;
                }

                int next = x + 1;
                out.write(next);
                out.flush();
                System.out.println("Клиент отправил: " + next);
            }

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
