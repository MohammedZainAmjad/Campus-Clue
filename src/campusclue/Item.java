
package campusclue;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public abstract class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id =
        UUID.randomUUID().toString().substring(0, 8).toUpperCase();

    private String name;
    private String category;
    private String description;
    private String location;
    private String reporter;
    private String contact;

    private LocalDate date;

    private ItemStatus status = ItemStatus.OPEN;

    // Stores the photograph location
    private String imagePath;

    // Constructor
    protected Item(String name, String category, String description,
                   String location, LocalDate date,
                   String reporter, String contact) {

        this.name = required(name, "Name");
        this.category = required(category, "Category");
        this.description = required(description, "Description");
        this.location = required(location, "Location");

        if (date == null) {
            throw new IllegalArgumentException("Date is required.");
        }

        this.date = date;
        this.reporter = required(reporter, "Reporter");
        this.contact = required(contact, "Contact");

        this.imagePath = null;
    }

    // Validates required fields
    private String required(String s, String label) {

        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException(
                label + " cannot be empty."
            );
        }

        return s.trim();
    }

    // Abstract method
    public abstract String getType();

    // Getter methods
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getReporter() {
        return reporter;
    }

    public String getContact() {
        return contact;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public String getImagePath() {
        return imagePath;
    }

    // Setter methods
    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
