package module14_Immutable_Class_Medium;

public class Employee {
    private final int id;
    private final String name;
    private final Address address;

    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
      //  this.address = address;

        this.address = new Address(address.getCity(),address.getCountry());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
       // return address;

        return new Address(address.getCity(), address.getCountry());
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    public static void main(String[] args) {

        Address address = new Address("Delhi", "India");

        Employee emp = new Employee(1,"Santvilas",address);
        address.setCity("Mumbai");

        System.out.println(emp);


    }

}
