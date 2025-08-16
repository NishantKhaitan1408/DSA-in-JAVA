public class statickey {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.schoolName = "DPS";
        
        System.out.println(s1.schoolName);
        System.out.println(s1.returnPercentage(10, 5, 5));
        Student s2 = new Student();
        System.out.println(s2.schoolName);
        System.out.println(Student.return_c());
    }
}
class Student{
    static int returnPercentage(int math, int phy, int chem){
        return (math + phy + chem)/3;
    }

    String name;
    int roll;

    static String schoolName="APJ";
    void setName(String name){
        this.name = name;
    }
    String getName(){
        return this.name;
    }
    static int count =0;
    public Student(){
        count++;
    }
    public static int return_c(){
        return count;
    }
}
