class Address {
    private String street;
    private String city;
    private String state;

    public Address(String street, String city, String state) {
        this.street = street;
        this.city = city;
        this.state = state;
    }

    public void display() {
        System.out.println("Street: " + street + ", City: " + city + ", State: " + state);
    }
}

class Person {
    private String name;
    private Address address; 
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.println("Name: " + name);
        address.display();
    }
}


class Student {
    private String name;
    private int age;
    private double gpa;

    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

  
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public void display() {
        System.out.println("Student Name: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}

public class CompositionDemo {
    public static void main(String[] args) {
        Address addr = new Address("MG Road", "Pune", "Maharashtra");
        Person p1 = new Person("Rajesh", addr);
        p1.display();

        Student s1 = new Student("Aarti", 21, 8.7);
        s1.display();
    }
}
