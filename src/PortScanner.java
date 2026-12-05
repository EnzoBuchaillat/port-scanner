import java.net.*;
import java.util.Scanner;

class PortScanner
{
    public static void main(String arg[]){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please Enter The IP Address : ");

        String ip = scanner.nextLine();
        int openPort = 0;
        int filteredPort = 0;
        int closedPort = 0;

        System.out.print("Do you want rapid scan(1) or complete scan(2) : ");
        int choice = scanner.nextInt();

        if(choice == 1){
            for(int i = 1; i < 1024; i++){
                try(Socket s = new Socket()){
                    s.connect(new InetSocketAddress(ip, i), 100);
                    System.out.println("Port Open : " + i);
                    openPort++;
                }   catch (ConnectException e){
                    closedPort++;
                }   catch (SocketTimeoutException e){
                    filteredPort++;
                }   catch (Exception e ){
                    System.out.println(e.getClass().getName());
                    System.out.println("Error : " + e.getMessage());
                    break;
                }
            }

        } else if (choice == 2) {
            for(int i = 1; i < 65536; i++){
                try(Socket s = new Socket()){
                    s.connect(new InetSocketAddress(ip, i), 100);
                    System.out.println("Port Open : " + i);
                    openPort++;
                }   catch (ConnectException e){
                    closedPort++;
                }   catch (SocketTimeoutException e){
                    filteredPort++;
                }   catch (Exception e ){
                    System.out.println(e.getClass().getName());
                    System.out.println("Error : " + e.getMessage());
                    break;
                }
            }
        } else {
            System.out.println("Your choice don't exist...");
        }
        System.out.println("Port Open : " + openPort + " | Port Closed : " + closedPort + " | Port Filtred : " + filteredPort);
    }
}