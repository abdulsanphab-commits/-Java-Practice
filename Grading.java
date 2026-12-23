import java.util.Scanner;

public class Grading {

    public static void main(String[] args) {
        System.out.println("UNIMAK GRADING SYSTEM");
        Scanner input= new Scanner(System.in);
        int mark;
        System.out.print("Enter mark: ");
        mark=input.nextInt();

        if(mark>=90 && mark<=100) {
            System.out.println("Grade: A+");
        }else if(mark>=86 && mark<=89) {
            System.out.println("Grade: A");
        }else if(mark>=75 && mark<=85) {
            System.out.println("Grade: A-");
        }else if(mark>=70 && mark<=74) {
            System.out.println("Grade: B+");
        }else if(mark>=65 && mark<=69) {
            System.out.println("Grade: B");
        }else if(mark>=60 && mark<=64) {
            System.out.println("Grade: B-");
        }else if(mark>=50 && mark<=59) {
            System.out.println("Grade: C+");
        }else if(mark>=46 && mark<=49) {
            System.out.println("Grade: C");
        }else if(mark>=40 && mark<=45) {
            System.out.println("Grade: C-");
        }else if(mark>=37 && mark<=39) {
            System.out.println("Grade: D");
        }else if(mark>=35 && mark<=36) {
            System.out.println("Grade: E");
        }else if(mark>=0 && mark<=34) {
            System.out.println("Grade: F");
        }else{
                System.out.println("Invalid");
                input.close();

        }
    }
}
