class Address {
    String city;
    Address(String city) {
        this.city = city;
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Shallow copy
    public Person shallowClone() throws CloneNotSupportedException {
        return (Person) super.clone();
    }

    // Deep copy
    public Person deepClone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = new Address(this.address.city); // new Address object
        return cloned;
    }

    @Override
    public String toString() {
        return "Person [Name=" + name + ", City=" + address.city + "]";
    }
}

public class PersonClone {
    public static void main(String[] args) throws CloneNotSupportedException {
        Person p1 = new Person("John", new Address("Delhi"));

        // Shallow Clone
        Person shallow = p1.shallowClone();
        // Deep Clone
        Person deep = p1.deepClone();

        // Modify original
        p1.address.city = "Mumbai";

        System.out.println("Original: " + p1);
        System.out.println("Shallow Clone: " + shallow);
        System.out.println("Deep Clone: " + deep);
    }
}

