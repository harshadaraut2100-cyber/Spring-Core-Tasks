
package Student;

public class Address 
{

    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private int pinCode;

    // Parameterized Constructor
    public Address(String houseNumber, String street,
                   String city, String state, int pinCode)
    {

        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    // Getter Methods
    public String getHouseNumber() 
    {
        return houseNumber;
    }

    public String getStreet()
    {
        return street;
    }

    public String getCity()
    {
        return city;
    }

    public String getState() 
    {
        return state;
    }

    public int getPinCode() 
    {
        return pinCode;
    }

    // Display Address
    public void displayAddress() 
    {

        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pin Code: " + pinCode);
    }
}
