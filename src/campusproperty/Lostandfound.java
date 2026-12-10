package campusproperty; 

public class Lostandfound {

    private int id;
    private String name;
    private String color;
    private String description;
    private String location; 
    private String ownerName;
    private String ownerContact; 
    private String status; 
    private String finderName;
    private String finderContact;

    public Lostandfound(int id, String name, String color, String description,
            String location, String ownerName, String ownerContact) {

        this.id = id;
        this.name = name;
        this.color = color;
        this.description = description;
        this.location = location;
        this.ownerName = ownerName;
        this.ownerContact = ownerContact;
        this.status = "LOST";
        this.finderName = "";
        this.finderContact = "";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public void setFound(String finderName, String finderContact) {
        this.status = "FOUND";
        this.finderName = finderName;
        this.finderContact = finderContact;
    }

    public void display() {
        System.out.println("----------------------------------");
        System.out.println("Item ID: " + id);
        System.out.println("Item Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Description: " + description);
        System.out.println("Lost Location: " + location);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Owner Contact: " + ownerContact);
        System.out.println("Status: " + status);

        if (status.equals("FOUND")) {
            System.out.println("Found By: " + finderName);
            System.out.println("Finder Contact: " + finderContact);
        }
    }
}