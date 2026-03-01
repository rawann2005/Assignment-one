import java.util.Scanner;

public class Hotel_Management {

    static int[] roomNum = {101, 102, 201, 202, 301};
    static String[] roomType = {"Single", "Single", "Double", "Double", "Suite"};
    static double[] price = {300, 300, 500, 500, 800};
    static boolean[] available = {true, true, true, true, true};

    static String[] guestName = new String[5];
    static String[] guestPhone = new String[5];
    static int[] bookedRoom = new int[5];
    static int[] stayDays = new int[5];
    static int guestCount = 0;

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n----- HOTEL MENU -----");
            System.out.println("1- Show available rooms");
            System.out.println("2- Book a room");
            System.out.println("3- Check out");
            System.out.println("4- Exit");
            System.out.print("Enter your Choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch(choice) {
                case 1:
                    showRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    checkOut();
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Wrong choice");
            }

        } while(choice != 4);
    }

    public static void showRooms() {
        System.out.println("\n Available Rooms:");
        System.out.println("------------------------");
        boolean found = false;

        for(int i = 0; i < 5; i++) {
            if(available[i]) {
                System.out.println("Room " + roomNum[i] +
                        " - " + roomType[i] +
                        " - " + price[i] + " EGP/night");
                found = true;
            }
        }

        if(!found) {
            System.out.println(" No rooms available");
        }
        System.out.println("------------------------");
    }

    public static void bookRoom() {
        if(guestCount >= 5) {
            System.out.println(" Hotel is fully booked!");
            return;
        }

        showRooms();

        System.out.print("\n Enter room number: ");
        int num = input.nextInt();
        input.nextLine();

        int index = -1;
        for(int i = 0; i < 5; i++) {
            if(roomNum[i] == num && available[i]) {
                index = i;
                break;
            }
        }

        if(index == -1) {
            System.out.println(" Room not available");
            return;
        }

        System.out.println("\n Enter your details:");
        System.out.print("Your name: ");
        guestName[guestCount] = input.nextLine();

        System.out.print("Your phone: ");
        guestPhone[guestCount] = input.nextLine();

        System.out.print("Number of nights: ");
        stayDays[guestCount] = input.nextInt();

        double totalPrice = price[index] * stayDays[guestCount];

        bookedRoom[guestCount] = index;
        available[index] = false;

        System.out.println("\n Booking confirmed!");
        System.out.println(" Name: " + guestName[guestCount]);
        System.out.println(" Phone: " + guestPhone[guestCount]);
        System.out.println(" Room: " + roomNum[index] + " (" + roomType[index] + ")");
        System.out.println(" Nights: " + stayDays[guestCount]);
        System.out.println(" Total price: " + totalPrice + " EGP");

        guestCount++;
    }

    public static void checkOut() {
        if(guestCount == 0) {
            System.out.println("\n No guests to check out");
            return;
        }

        System.out.println("\n Current guests:");
        for(int i = 0; i < guestCount; i++) {
            int r = bookedRoom[i];
            System.out.println((i+1) + ". " + guestName[i] +
                    " - Room " + roomNum[r] +
                    " - " + stayDays[i] + " nights");
        }

        System.out.print("\n Enter guest number to check out: ");
        int g = input.nextInt() - 1;

        if(g < 0 || g >= guestCount) {
            System.out.println(" Wrong number");
            return;
        }

        int r = bookedRoom[g];
        double total = price[r] * stayDays[g];

        System.out.println("\n Bill for " + guestName[g] + ":");
        System.out.println("Room " + roomNum[r] + " - " + stayDays[g] + " nights");
        System.out.println("Total: " + total + " EGP");

        available[r] = true;

        for(int i = g; i < guestCount - 1; i++) {
            guestName[i] = guestName[i+1];
            guestPhone[i] = guestPhone[i+1];
            bookedRoom[i] = bookedRoom[i+1];
            stayDays[i] = stayDays[i+1];
        }
        guestCount--;

        System.out.println(" Check out complete. Thank you!");
    }
}