import java.util.HashMap;
/**
 * Write a description of class Maptester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Maptester
{
    // instance variables - replace the example below with your own
    private int x;
    
    private HashMap<String, String> contacts;

    /**
     * Constructor for objects of class Maptester
     */
    public Maptester()
    {
        // initialise instance variables
        contacts = new HashMap<>();
    }
    
    public String lookupNumber(String name)
    {
        return contacts.get(name);
    }
}