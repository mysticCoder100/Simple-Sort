public class Person {
    private final String firstname;
    private final String lastname;
    private final int age;

    public Person(String firstname, String lastname, int age) {
        this.age = age;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public void displayPerson()
    {
        System.out.print("Last name: "+ lastname);
        System.out.print(", First name: "+ firstname);
        System.out.println(", Age: "+ age);
    }

    public String getLastname() {
        return lastname;
    }
}
