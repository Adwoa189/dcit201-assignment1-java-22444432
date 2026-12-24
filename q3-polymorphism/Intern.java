// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}