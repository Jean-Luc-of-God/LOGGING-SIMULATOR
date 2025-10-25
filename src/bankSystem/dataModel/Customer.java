package bankSystem.dataModel;

import java.time.LocalDateTime;

public class Customer {
    private String customerFirstName;
    private String customerLastName;
    private String customerNumber;
    private String customerNationalId;

    public Customer(String customerFirstName, String customerLastName, String customerNumber, String customerNationalId, String address, String email, int id) {
        this.customerFirstName = customerFirstName;
        this.customerLastName = customerLastName;
        this.customerNumber = customerNumber;
        this.customerNationalId = customerNationalId;
        this.address = address;
        this.email = email;
        this.id = id;
    }

    private String address;
    private String email;

    public String getCustomerFirstName() {
        return customerFirstName;
    }

    public void setCustomerFirstName(String customerFirstName) {
        this.customerFirstName = customerFirstName;
    }

    public String getCustomerLastName() {
        return customerLastName;
    }

    public void setCustomerLastName(String customerLastName) {
        this.customerLastName = customerLastName;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNationalId() {
        return customerNationalId;
    }

    public void setCustomerNationalId(String customerNationalId) {
        this.customerNationalId = customerNationalId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;






}
