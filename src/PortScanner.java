import java.net.*;
import java.util.*;

class PortScanner
{
    public static void main(String arg[]){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please Enter The IP Address : ");

        String ip = scanner.nextLine();

        System.out.print("Do you want rapid scan(1) or complete scan(2) : ");
        int choice = scanner.nextInt();

        if(choice == 1){
            scan(ip, 1, 1023);
        } else if (choice == 2) {
            scan(ip, 1, 65534);
        } else {
            System.out.println("Your choice don't exist...");
        }
    }

    public static void scan(String ip, int startPort, int endPort){
        Map<Integer, String> ports = new HashMap<>();
        ports.put(80, "HTTP");
        ports.put(443, "HTTPS");
        ports.put(53, "DNS");
        ports.put(22, "SSH");
        ports.put(20, "FTP");
        ports.put(21, "FTP");
        ports.put(25, "SMTP");
        ports.put(110, "POP3");
        ports.put(143, "IMAP");
        ports.put(3389, "RDP");
        ports.put(3306, "MySQL");
        ports.put(8080, "HTTP Alternative");

        int openPort = 0;
        int filteredPort = 0;
        int closedPort = 0;

        for(int i = startPort; i <= endPort; i++){
            try(Socket s = new Socket()){
                s.connect(new InetSocketAddress(ip, i), 100);
                System.out.printf("Port Open : %d, Service : %s%n",i, ports.getOrDefault(i, "Unknow"));
                openPort++;
            } catch (ConnectException e){
                closedPort++;
            } catch (SocketTimeoutException e){
                filteredPort++;
            } catch (Exception e){
                System.out.println(e.getClass().getName());
                System.out.println("Error : " + e.getMessage());
                break;
            }
        }
        System.out.println("Port Open : " + openPort + " | Port Closed : " + closedPort + " | Port Filtered : " + filteredPort);
    }
}