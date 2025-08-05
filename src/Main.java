import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Employee Details: ");
        System.out.print("Enter the Employee Name: ");
        String name=scan.next();
        System.out.print("Enter the Employee ID: ");
        String id=scan.next();
        System.out.print("Enter the Employee Department: ");
        String department=scan.next();
        System.out.println();

        boolean valid_id=Employee.validID(id);

        Employee employee=new Employee(id,name,department);
        employee.showDetails(id,name,department);
        System.out.println("Valid ID: "+valid_id);
        System.out.println();

        TrainingModule trainingModule=new TrainingModule();
        trainingModule.setTitle("Java Basics");
        trainingModule.setDurationInHrs(10);
        employee.setTrainingModule(trainingModule);
        System.out.println(trainingModule);
        System.out.println();

        employee.calculateBonus(5000);
        employee.calculateBonus(5000,5);
        System.out.println();

        StringAnalyzer stringAnalyzer=new StringAnalyzer();
        String str="Welcome to HDFC Life";
        stringAnalyzer.setStr(str);
        System.out.println("Original: "+str);
        System.out.println("Reversed: "+stringAnalyzer.reverseString(str));
        System.out.println();

        stringAnalyzer.stringComparsion();

        ArrayTask arrayTask=new ArrayTask();
        arrayTask.oneDArray();
        arrayTask.sumArgs(args);


    }
}