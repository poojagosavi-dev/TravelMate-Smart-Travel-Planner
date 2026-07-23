import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String name = "";
    static String destination = "";
    static int days = 0;
    static int travellers = 0;
    static double budget = 0;

    static String transport = "";
    static String hotel = "";

    static String[] places = {
            "Goa",
            "Manali",
            "Kashmir",
            "Kerala",
            "Jaipur",
            "Ooty",
            "Ladakh",
            "Andaman",
            "Shimla",
            "Darjeeling",
            "Rishikesh",
            "Udaipur"
    };

    // Welcome Screen
    public static void welcome() {

        System.out.println("=======================================================");
        System.out.println("            TRAVELMATE ");
        System.out.println("          SMART TRAVEL PLANNER");
        System.out.println("=======================================================");
        System.out.println("Plan Your Dream Vacation Easily!");
        System.out.println();
    }

    // View Destinations
    public static void viewDestinations() {

        System.out.println("\n========= AVAILABLE DESTINATIONS =========");

        for (int i = 0; i < places.length; i++) {

            System.out.println((i + 1) + ". " + places[i]);

        }

    }

    // Plan Trip
    public static void planTrip() {

        System.out.print("\nEnter Your Name : ");
        name = sc.nextLine();

        viewDestinations();

        System.out.print("\nChoose Destination Number : ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice >= 1 && choice <= places.length)
            destination = places[choice - 1];
        else {
            System.out.println("Invalid Destination!");
            return;
        }

        System.out.print("Number of Travellers : ");
        travellers = sc.nextInt();

        System.out.print("Number of Days : ");
        days = sc.nextInt();

        System.out.print("Enter Budget : ");
        budget = sc.nextDouble();
        sc.nextLine();

        System.out.println("\nChoose Transport");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Flight");

        int t = sc.nextInt();
        sc.nextLine();

        switch (t) {

            case 1:
                transport = "Bus";
                break;

            case 2:
                transport = "Train";
                break;

            case 3:
                transport = "Flight";
                break;

            default:
                transport = "Bus";
        }

        System.out.println("\nChoose Hotel");
        System.out.println("1. Budget");
        System.out.println("2. Standard");
        System.out.println("3. Luxury");

        int h = sc.nextInt();
        sc.nextLine();

        switch (h) {

            case 1:
                hotel = "Budget";
                break;

            case 2:
                hotel = "Standard";
                break;

            case 3:
                hotel = "Luxury";
                break;

            default:
                hotel = "Budget";
        }

        System.out.println("\nTrip Planned Successfully!");
    }
    // Budget Calculator
    public static void budgetCalculator() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        double travelCost = budget * 0.30;
        double hotelCost = budget * 0.40;
        double foodCost = budget * 0.15;
        double sightseeingCost = budget * 0.10;
        double shoppingCost = budget * 0.05;

        System.out.println("\n========== BUDGET BREAKDOWN ==========");
        System.out.println("Travel Cost      : ₹" + travelCost);
        System.out.println("Hotel Cost       : ₹" + hotelCost);
        System.out.println("Food Cost        : ₹" + foodCost);
        System.out.println("Sightseeing Cost : ₹" + sightseeingCost);
        System.out.println("Shopping Cost    : ₹" + shoppingCost);
    }

    // Weather Information
    public static void weatherInfo() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        System.out.println("\n========== WEATHER ==========");

        switch(destination){

            case "Goa":
                System.out.println("30°C | Sunny");
                break;

            case "Manali":
                System.out.println("18°C | Cold");
                break;

            case "Kashmir":
                System.out.println("10°C | Snowy");
                break;

            case "Kerala":
                System.out.println("28°C | Humid");
                break;

            case "Jaipur":
                System.out.println("35°C | Hot");
                break;

            case "Ooty":
                System.out.println("20°C | Pleasant");
                break;

            case "Ladakh":
                System.out.println("8°C | Very Cold");
                break;

            case "Andaman":
                System.out.println("29°C | Tropical");
                break;

            case "Shimla":
                System.out.println("16°C | Cool");
                break;

            case "Darjeeling":
                System.out.println("17°C | Pleasant");
                break;

            case "Rishikesh":
                System.out.println("27°C | Warm");
                break;

            case "Udaipur":
                System.out.println("32°C | Sunny");
                break;
        }
    }
    // Packing Checklist
    public static void packingChecklist() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        System.out.println("\n========== PACKING CHECKLIST ==========");

        switch (destination) {

            case "Goa":
            case "Andaman":
                System.out.println("✔ Sunglasses");
                System.out.println("✔ Sunscreen");
                System.out.println("✔ Beach Wear");
                System.out.println("✔ Water Bottle");
                System.out.println("✔ Flip-Flops");
                break;

            case "Manali":
            case "Kashmir":
            case "Ladakh":
            case "Shimla":
            case "Darjeeling":
                System.out.println("✔ Jacket");
                System.out.println("✔ Gloves");
                System.out.println("✔ Woolen Cap");
                System.out.println("✔ Boots");
                System.out.println("✔ Thermal Wear");
                break;

            default:
                System.out.println("✔ Comfortable Clothes");
                System.out.println("✔ Shoes");
                System.out.println("✔ Water Bottle");
                System.out.println("✔ Mobile Charger");
                System.out.println("✔ First Aid Kit");
        }
    }

    // Local Food Guide
    public static void localFoodGuide() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        System.out.println("\n========== LOCAL FOOD ==========");

        switch (destination) {

            case "Goa":
                System.out.println("• Fish Curry");
                System.out.println("• Prawn Balchao");
                System.out.println("• Bebinca");
                break;

            case "Jaipur":
                System.out.println("• Dal Baati");
                System.out.println("• Ghevar");
                System.out.println("• Laal Maas");
                break;

            case "Kerala":
                System.out.println("• Appam");
                System.out.println("• Puttu");
                System.out.println("• Kerala Sadya");
                break;

            default:
                System.out.println("Try the famous local cuisine of " + destination);
        }
    }

    // Tourist Attractions
    public static void touristAttractions() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        System.out.println("\n========== TOURIST ATTRACTIONS ==========");

        switch (destination) {

            case "Goa":
                System.out.println("• Baga Beach");
                System.out.println("• Dudhsagar Falls");
                System.out.println("• Fort Aguada");
                break;

            case "Manali":
                System.out.println("• Solang Valley");
                System.out.println("• Rohtang Pass");
                System.out.println("• Hadimba Temple");
                break;

            case "Kerala":
                System.out.println("• Munnar");
                System.out.println("• Alleppey");
                System.out.println("• Kovalam Beach");
                break;

            default:
                System.out.println("Visit the famous attractions of " + destination);
        }
    }
    // Trip Summary
    public static void tripSummary() {

        if (destination.equals("")) {
            System.out.println("\nPlease plan your trip first!");
            return;
        }

        System.out.println("\n============= TRIP SUMMARY =============");
        System.out.println("Name           : " + name);
        System.out.println("Destination    : " + destination);
        System.out.println("Travellers     : " + travellers);
        System.out.println("Days           : " + days);
        System.out.println("Budget         : ₹" + budget);
        System.out.println("Transport      : " + transport);
        System.out.println("Hotel          : " + hotel);
        System.out.println("========================================");
        System.out.println("Have a Safe and Happy Journey!");
    }

    public static void main(String[] args) {

        int choice;

        do {

            welcome();

            System.out.println("1. View Destinations");
            System.out.println("2. Plan My Trip");
            System.out.println("3. Budget Calculator");
            System.out.println("4. Weather Information");
            System.out.println("5. Packing Checklist");
            System.out.println("6. Local Food Guide");
            System.out.println("7. Tourist Attractions");
            System.out.println("8. Trip Summary");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewDestinations();
                    break;

                case 2:
                    planTrip();
                    break;

                case 3:
                    budgetCalculator();
                    break;

                case 4:
                    weatherInfo();
                    break;

                case 5:
                    packingChecklist();
                    break;

                case 6:
                    localFoodGuide();
                    break;

                case 7:
                    touristAttractions();
                    break;

                case 8:
                    tripSummary();
                    break;

                case 9:
                    System.out.println("\nThank you for using TravelMate!");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

            if (choice != 9) {
                System.out.println("\nPress Enter to continue...");
                sc.nextLine();
            }

        } while (choice != 9);

        sc.close();
    }
}