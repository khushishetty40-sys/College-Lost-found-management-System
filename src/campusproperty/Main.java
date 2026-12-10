package campusproperty;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Lostandfound> itemList = new ArrayList<Lostandfound>();

        int itemId = 1;
        int choice;

        System.out.println("------ COLLEGE LOST AND FOUND SYSTEM ------");

        while (true) {

            System.out.println("\n1. Public User");
            System.out.println("2. Staff Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    while (true) {

                        System.out.println("\n------ PUBLIC USER MENU ------");
                        System.out.println("1. Report Lost Item");
                        System.out.println("2. View All Lost Items");
                        System.out.println("3. Back to Main Menu");
                        System.out.print("Enter choice: ");
                        choice = sc.nextInt();
                        sc.nextLine();

                        switch (choice) {

                            case 1:

                                System.out.print("Enter Item Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter Item Color: ");
                                String color = sc.nextLine();

                                System.out.print("Enter Description: ");
                                String description = sc.nextLine();

                                System.out.print("Where was it lost? ");
                                String location = sc.nextLine();

                                System.out.print("Enter Owner Name: ");
                                String ownerName = sc.nextLine();

                                System.out.print("Enter Contact Number: ");
                                String ownerContact = sc.nextLine();

                                Lostandfound item = new Lostandfound(
                                        itemId, name, color, description,
                                        location, ownerName, ownerContact);

                                itemList.add(item);

                                System.out.println("\nItem reported successfully!");
                                System.out.println("Your Item ID is: " + itemId);

                                itemId++;

                                break;

                            case 2:

                                System.out.println("\n------ ALL LOST ITEMS ------");

                                boolean found = false;

                                for (Lostandfound obj : itemList) {

                                    if (obj.getStatus().equals("LOST")) {
                                        obj.display();
                                        found = true;
                                    }
                                }

                                if (!found) {
                                    System.out.println("No lost items available.");
                                }

                                break;

                            case 3:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                        if (choice == 3) {
                            break;
                        }
                    }

                    break;

                case 2:

                    System.out.println("\n------ STAFF LOGIN ------");

                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    if (username.equals("admin") && password.equals("1234")) {

                        System.out.println("\nLogin Successful!");

                        while (true) {

                            System.out.println("\n------ STAFF MENU ------");
                            System.out.println("1. View All Lost Items");
                            System.out.println("2. View Found Items");
                            System.out.println("3. Report Found Item");
                            System.out.println("4. Logout");
                            System.out.print("Enter choice: ");
                            choice = sc.nextInt();
                            sc.nextLine();

                            switch (choice) {

                                case 1:

                                    System.out.println("\n------ LOST ITEMS ------");

                                    boolean lostFound = false;

                                    for (Lostandfound obj : itemList) {

                                        if (obj.getStatus().equals("LOST")) {
                                            obj.display();
                                            lostFound = true;
                                        }
                                    }

                                    if (!lostFound) {
                                        System.out.println("No lost items available.");
                                    }

                                    break;

                                case 2:

                                    System.out.println("\n------ FOUND ITEMS ------");

                                    boolean foundItems = false;

                                    for (Lostandfound obj : itemList) {

                                        if (obj.getStatus().equals("FOUND")) {
                                            obj.display();
                                            foundItems = true;
                                        }
                                    }

                                    if (!foundItems) {
                                        System.out.println("No found items available.");
                                    }

                                    break;

                                case 3:

                                    System.out.print("Enter Item ID: ");
                                    int id = sc.nextInt();
                                    sc.nextLine();

                                    Lostandfound selectedItem = null;

                                    for (Lostandfound obj : itemList) {

                                        if (obj.getId() == id) {
                                            selectedItem = obj;
                                            break;
                                        }
                                    }

                                    if (selectedItem == null) {

                                        System.out.println("Item ID not found.");

                                    } else if (selectedItem.getStatus().equals("FOUND")) {

                                        System.out.println("This item is already marked as FOUND.");

                                    } else {

                                        System.out.print("Enter Finder Name: ");
                                        String finderName = sc.nextLine();

                                        System.out.print("Enter Finder Contact: ");
                                        String finderContact = sc.nextLine();

                                        selectedItem.setFound(finderName, finderContact);

                                        System.out.println("\nItem status updated successfully!");
                                        System.out.println("New Status: FOUND");
                                    }

                                    break;

                                case 4:

                                    System.out.println("Staff logged out successfully.");
                                    break;

                                default:

                                    System.out.println("Invalid choice!");
                            }

                            if (choice == 4) {
                                break;
                            }
                        }

                    } else {

                        System.out.println("Invalid Username or Password!");
                    }

                    break;

                case 3:

                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}