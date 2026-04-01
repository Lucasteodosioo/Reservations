import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservations {
    private int roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservations(int roomNumber, LocalDate checkIn, LocalDate checkOut) throws IllegalAccessException{
        if (!checkOut.isAfter(checkIn)){
            throw new IllegalAccessException("Check-out deve ser depois do check-in");
        }

        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public long duration(){
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    @Override
    public String toString(){
        return String.format("Reservation room: %s\nCheck-in date: %s\nCheck-out date: %s\nDias: %s", this.roomNumber
                , checkIn, checkOut, duration());
    }

}
