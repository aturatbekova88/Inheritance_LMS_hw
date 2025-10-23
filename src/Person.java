public class Person {

    private String name;
    private String designation;

    public Person() {
    }

    public Person(String name, String designation) {
        this.name = name;
        this.designation = designation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String learn() {
        return name + " is learning";
    }

    public String walk() {
        return name + " is walking";
    }

    public String eat() {
        return name + " is eating";
    }

    @Override
    public String toString() {
        return "=== Person ===" +
                "\nname: " + name +
                "\ndesignation: " + designation;
    }
}
