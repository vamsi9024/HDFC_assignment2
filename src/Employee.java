import java.util.Scanner;

public class Employee {
    private int id;
    private String name;
    private String department;

    public TrainingModule getTrainingModule() {
        return trainingModule;
    }

    public void setTrainingModule(TrainingModule trainingModule) {
        this.trainingModule = trainingModule;
    }

    private TrainingModule trainingModule;

    public Employee(){

    }

    public Employee(String id, String name, String department) {
        this();
        this.name = name;
        this.department = department;
    }


    public void showDetails(String id,String name,String department){
        System.out.println("Employee Info: ");
        System.out.print("Name: "+id+" | ");
        System.out.print("ID: "+name+" | ");
        System.out.println("Department: "+department);
    }

    public static boolean validID(String id){

        if(id.length()!=5){
            return false;
        }
        for(char s:id.toCharArray()){
            if(s>='0' && s<='9'){
                continue;
            }
            else{
                return false;
            }
        }
        return true;
    }

    public void calculateBonus(int base){
        System.out.println("Bonus (base "+base+"): "+base*0.1);
    }

    public void calculateBonus(int base,int rating){
        System.out.println("Bonus (base "+base+", rating "+rating+"):"+((base*0.1)+(rating*100)));
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
