import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        int choice;

        do {

            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT =====");
            System.out.println("1. Insert Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Rent Vehicle");
            System.out.println("5. Display Rental Charges");
            System.out.println("6. Delete Vehicle");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Vehicle Type (Car/Bike/Truck): ");
                    String type = sc.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = sc.nextDouble();

                    Vehicle v = null;

                    if (type.equalsIgnoreCase("Car")) {
                        v = new Car(id, name, rent, "Available");
                    }
                    else if (type.equalsIgnoreCase("Bike")) {
                        v = new Bike(id, name, rent, "Available");
                    }
                    else if (type.equalsIgnoreCase("Truck")) {
                        v = new Truck(id, name, rent, "Available");
                    }
                    else {
                        System.out.println("Invalid Vehicle Type!");
                        break;
                    }

                    dao.insertVehicle(v);
                    break;

                case 2:
                    dao.displayAvailableVehicles();
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();

                    dao.searchVehicle(searchId);
                    break;

                case 4:
                    System.out.print("Enter Vehicle ID to Rent: ");
                    int rentId = sc.nextInt();

                    dao.rentVehicle(rentId);
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    int chargeId = sc.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    if (days <= 0) {
                        System.out.println("Days must be greater than zero!");
                    } else {
                        dao.displayRentalCharges(chargeId, days);
                    }
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteVehicle(deleteId);
                    break;

                case 7:
                    System.out.println("Thank you for using Vehicle Rental System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}