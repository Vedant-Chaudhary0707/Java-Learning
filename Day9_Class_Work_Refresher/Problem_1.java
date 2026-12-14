
import java.util.Scanner;

class InvalidNameException extends Exception {

    InvalidNameException(String message) {
        super(message);
    }
}

class InvalidSeatsException extends Exception {

    InvalidSeatsException(String message) {
        super(message);
    }
}

class InvalidCategoryException extends Exception {

    InvalidCategoryException(String message) {
        super(message);
    }
}

class InvalidEarlyBirdException extends Exception {

    InvalidEarlyBirdException(String message) {
        super(message);
    }
}

class DetailsValidator {

    static void verifyName(String name) throws InvalidNameException {
        if (name.length() < 3) {
            throw new InvalidNameException("Please Enter a valid Name");
        }
        System.out.println("Welcome :" + name);
    }

    static void verifySeats(int seats) throws InvalidSeatsException {
        if (seats < 1 || seats > 10) {
            throw new InvalidSeatsException("Please Enter a valid Number of Seats");
        }
        System.out.println("Number of Seats Booked: " + seats);
    }

    static void verifyCategory(int category) throws InvalidCategoryException {
        if (category != 1 && category != 2) {
            throw new InvalidCategoryException("Please Enter a valid Category");
        }
        System.out.println("Ticket Category Selected: " + category);
    }

    static void verifyEarlyBird(String earlyBird) throws InvalidEarlyBirdException {
        if (!earlyBird.equalsIgnoreCase("Y") && !earlyBird.equalsIgnoreCase("N")) {
            throw new InvalidEarlyBirdException("Please Enter a valid Response (Y/N)");
        }
        System.out.println("Early Bird Status: " + earlyBird);
    }
}

class Calculation {

    static void Calc(int category, int seats, String earlyBird) {
        int StudentPrice = 1200;
        int ProfessionalPrice = 2000;
        float Totalprice = 0;
        if(seats >= 5){
            if(category == 1 && earlyBird.equalsIgnoreCase("Y")){
                Totalprice = Totalprice + StudentPrice * seats;
                Totalprice = Totalprice - Totalprice*(10/100);
                Totalprice = Totalprice - Totalprice*(5/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
            else if(category == 1 && earlyBird.equalsIgnoreCase("N")){
                Totalprice = Totalprice + StudentPrice * seats;
                Totalprice = Totalprice - Totalprice*(5/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
            else if(category == 2 && earlyBird.equalsIgnoreCase("Y")){
                Totalprice = Totalprice + ProfessionalPrice * seats;
                Totalprice = Totalprice - Totalprice*(10/100);
                Totalprice = Totalprice - Totalprice*(5/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
            if(category == 2 && earlyBird.equalsIgnoreCase("N")){
                Totalprice = Totalprice + ProfessionalPrice * seats;
                Totalprice = Totalprice - Totalprice*(5/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
        }
        else{
            if(category == 1 && earlyBird.equalsIgnoreCase("Y")){
                Totalprice += StudentPrice * seats;
                Totalprice -= Totalprice*(10/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
            else if(category == 1 && earlyBird.equalsIgnoreCase("N")){
                Totalprice += StudentPrice * seats;
                System.out.println("Discount Price is: " + Totalprice);
            }
            else if(category == 2 && earlyBird.equalsIgnoreCase("Y")){
                Totalprice += ProfessionalPrice * seats;
                Totalprice -= Totalprice*(10/100);
                System.out.println("Discount Price is: " + Totalprice);
            }
            if(category == 2 && earlyBird.equalsIgnoreCase("N")){
                Totalprice += ProfessionalPrice * seats;
                System.out.println("Discount Price is: " + Totalprice);
            }
        }

        Totalprice += Totalprice * (18 / 100);

        System.out.println("Total Price: " + Totalprice);

    }
}

public class Problem_1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            System.out.println("Enter the Name: ");
            String name = sc.nextLine();
            System.out.println("Enter the Number of Seats: ");
            int seats = sc.nextInt();
            System.out.println("Choose a Ticket Category: \n1. Students \n2. Professional");
            int category = sc.nextInt();
            System.out.println("Are You an Early Bird? (Y/N): ");
            String earlyBird = sc.next();
            DetailsValidator.verifyName(name);
            DetailsValidator.verifySeats(seats);
            DetailsValidator.verifyCategory(category);
            DetailsValidator.verifyEarlyBird(earlyBird);
            Calculation.Calc(category, seats, earlyBird);
        } catch (InvalidNameException | InvalidSeatsException | InvalidCategoryException | InvalidEarlyBirdException e) {
            System.out.println(e.getMessage());
        }

    }

}
