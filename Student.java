public class Student {
    public String name;
    public int ID;
    public int age;
    public double height;


    public void studentDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + ID);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
    }
    public static void main(String[] args) {
        Student stu = new Student();

        stu.name = "Abdul Sanpha Bangura";
        stu.ID = 14240;
        stu.age = 21;
        stu.height = 7.5;

        stu.studentDetails();
    }
}
