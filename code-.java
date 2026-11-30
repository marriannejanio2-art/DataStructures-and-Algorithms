import java.util.ArrayList;

// Abstract class defining structure and behavior
abstract class AbstractClassArrayList {
    protected ArrayList<String> fruits = new ArrayList<>();

    // Abstract method to be overridden by subclass
    public abstract void performOperations();

    // Utility display method
    public void displayFruits(String message) {
        System.out.println(message);
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}

// Subclass executing specific ArrayList operations
class SubClassArrayList extends AbstractClassArrayList {
    @Override
    public void performOperations() {
        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        displayFruits("ArrayList after adding elements:");

        // Removing element
        fruits.remove("Banana");

        // Accessing element
        System.out.println("Element at index 1: " + fruits.get(1));

        displayFruits("Updated ArrayList values:");
    }
}

// Main class to run the program
public class MainArrayList {
    public static void main(String[] args) {
        SubClassArrayList obj = new SubClassArrayList();
        obj.performOperations();
    }
}