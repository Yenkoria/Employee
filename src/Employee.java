public class Employee {
   private String name;
   private String position;
   private String email;
   private String phoneNumber;
   private int age;
    public Employee(String name, String position
            , String email, String phoneNumber
            , int age) {
        this.name = name;
        this.position = position;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.age = age;

    }
    public String getName() {
        return name;

    }
    public String getPosition() {
        return  position;

    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public int getAge() {
        return age;

    }


    public static void main(String[] args) {
        Employee employee1 = new Employee("name","position"
                ,"email","phoneNumber",30);
        System.out.println("Name: "+employee1.getName()
                +" ,position: " +employee1.getPosition()
                +" ,email: "+employee1.getEmail()
                +" ,phoneNumber: "+employee1.getPhoneNumber()
                +" ,age: "+employee1.getAge());


    }
}
