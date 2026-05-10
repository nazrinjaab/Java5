public class Employee {

    public String company="ABB Tech";
    protected double salary = 2000;
    private String password = "Salam123";
    int experienceYears = 2;



    public void printDetails() {
        System.out.println("Company: " + company);
        System.out.println("Salary: " + salary);
        System.out.println("Password: " + password);
        System.out.println("Experience Years: " + experienceYears);
    }



    void first(){
        System.out.println(company);
    }

    void second(){
        System.out.println(salary);
    }

   private void third(){
        System.out.println(password); //private yazmasaq voidle versek mainde cagira bilerik.
    }

    void fourth(){
        System.out.println(experienceYears);
    }
}
