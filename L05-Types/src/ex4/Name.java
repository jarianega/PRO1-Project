package ex4;

import java.util.Locale;

public class Name {
    private final String firstName;
    private final String middleName;
    private final String lastName;

    public Name(String firstName, String lastName){
        this.firstName = firstName;
        this.middleName = "";
        this.lastName = lastName;
    }

    public Name(String firstName, String middleName, String lastName){
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public String getFullName(){
        return firstName + " " + middleName + " " + lastName;
    }

    public String getUsername(){
        return firstName.substring(0, 2).toUpperCase() + middleName.length() + lastName.substring(lastName.length()-2).toLowerCase();
    }

    public String getInits(){
        return firstName.substring(0, 1) + lastName.substring(0, 1);
    }

    public String getCryptoInits(int count){
        char firstNameCryptoInit_char = firstName.charAt(0);
        char lastNameCryptoInit_char = lastName.charAt(0);
        int firstNameCryptoInit_int = firstNameCryptoInit_char + count;
        int lastNameCryptoInit_int = lastNameCryptoInit_char + count;
        return firstNameCryptoInit_int + "" + lastNameCryptoInit_int;
    }

}
