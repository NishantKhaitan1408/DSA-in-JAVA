class Student{
    String name;
    int roll;
    Student(){ //default constructor/non-parameterized constructor
        System.out.println("Constructor is called...");
    }
    Student(String name){  //parameterized constructor
        this.name = name;
    }
    Student(int roll){  //parameterised constrcutor
        this.roll = roll;
    }
}

class constructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Nishant");
    }
}
