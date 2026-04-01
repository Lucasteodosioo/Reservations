import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try{
            int roomNumber = getRoomNumber(sc);

            String checkIn = getCheckIn(sc);

            String checkOut = getCheckOut(sc);

            LocalDate checkin = LocalDate.parse(checkIn, fmt);
            LocalDate checkout = LocalDate.parse(checkOut, fmt);

            Reservations reservations = new Reservations(roomNumber,checkin, checkout);

            System.out.println(reservations);
        }
        catch (DateTimeParseException e){
            System.out.println("Erro de data inválida, use o formato xx/yy/zzzz");
        }
        catch (IllegalAccessException e){
            System.out.println("Erro: " + e.getMessage());
        }


    }

    private static String getCheckOut(Scanner sc) {
        System.out.println("Check-out date (dd/MM/yyyy): ");
        String checkOut = sc.nextLine();
        return checkOut;
    }

    private static String getCheckIn(Scanner sc) {
        System.out.println("Check-in date (dd/MM/yyyy): ");
        String checkIn = sc.nextLine();
        return checkIn;
    }

    private static int getRoomNumber(Scanner sc) {
        System.out.println("Informe o quarto: ");

        int roomNumber = sc.nextInt();
        sc.nextLine();
        return roomNumber;
    }
}
