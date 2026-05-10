public class Person {

    private String name;
    private int age;

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if(age<0){
            System.out.println("invalid");
        }else{
            this.age = age;
        }

    }

    public void setName(String name) {
        this.name = name;
    }
}
