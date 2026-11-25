package model;

public class CustomerProfile {
    private String name;
    private String occupation;
    private String phone;
    private String address;
    private double income;


    public CustomerProfile(String name, String occupation ,String phone,String address, double income){
        this.name = name;
        this.occupation = occupation;
        this.phone = phone;
        this.address = (address.length() <= 200) ? address : address.substring(0,200);
        this.income = (income >= 0) ? income : 0; // Negative value blocked.

    }
    public String getName(){
        return name;
    }
    public String getOccupation(){
        return occupation;
    }
    public String getPhone(){
        return phone;
    }
    public String getAddress(){
        return address;
    }
    public double getIncome() {
        return income;
    }
}
