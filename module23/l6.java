class Person {
    public String name = "Alice";
    private int age = 25;
    protected String city = "Dhaka";
    String country = "Bangladesh"; // default

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
    }
}

public class AccessExample {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println(p.name);
        // System.out.println(p.age); // ❌ not accessible (private)
        System.out.println(p.city);
        System.out.println(p.country);
    }
}
