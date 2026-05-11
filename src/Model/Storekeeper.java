package Model;

public class Storekeeper extends Employee{
        public Storekeeper() {
        this.options = new Option[] {};
    }

    public Storekeeper(int iD, String firstName, String lastName, String email, String phoneNumber, String address,
            double salary) {
        ID = iD;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.salary = salary;
        this.options = new Option[] {};
    }
}
