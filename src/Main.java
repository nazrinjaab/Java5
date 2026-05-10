//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Person person = new Person();
    person.setName("Nazrin");
    person.setAge(20);
    person.setAge(-1);
    System.out.println(person.getName());
    System.out.println(person.getAge());  //1

    System.out.println("-----------------------------");



    Employee employee = new Employee();

    employee.printDetails();  //full cagirmaq
    System.out.println("-----------------------------");

    employee.first();
    employee.second();
    //employee.third();
    employee.fourth();

    System.out.println("-----------------------------");

    System.out.println(employee.company);
    System.out.println(employee.salary);
    System.out.println(employee.experienceYears);
    //System.out.println(employee.password);   //2

    System.out.println("-----------------------------");

    Dog dog = new Dog();
   dog.makeSound();
   dog.bark();   //3

    System.out.println("-----------------------------");


    Car car = new Car("KIA",2021, "Forte");
    car.printInfo(); //4

    System.out.println("-----------------------------");


    Book book = new Book("sparkling",2009);
    System.out.println(book.toString());
    System.out.println(book.hashCode());
    System.out.println(book.getClass());//5


    System.out.println("-----------------------------");

    Admin admin = new Admin("high");
    admin.setPassword("12345");
    admin.setUsername("abeille.nn");
    System.out.println(admin.getPassword());
    System.out.println(admin.getUsername());
    System.out.println(admin.adminLevel); //6






}
