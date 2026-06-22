// File: UniversitySystem.java

// Base class
class Person {
    protected String name;
    protected int age;
    protected String email;

    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public void introduce() {
        System.out.println("Hi! I'm " + name + ", " + age + " years old.");
    }

    public void getContactInfo() {
        System.out.println("Email: " + email);
    }
}

// Subclass 1
class Student extends Person {
    private String studentId;
    private String major;

    public Student(String name, int age, String email, String studentId, String major) {
        super(name, age, email);
        this.studentId = studentId;
        this.major = major;
    }

    public void attendLecture() {
        System.out.println(name + " is attending a " + major + " lecture.");
    }

    public void submitAssignment() {
        System.out.println("Assignment submitted by " + studentId);
    }
}

// Subclass 2
class Professor extends Person {
    private String department;

    public Professor(String name, int age, String email, String department) {
        super(name, age, email);
        this.department = department;
    }

    public void conductClass() {
        System.out.println("Prof. " + name + " is teaching " + department + ".");
    }
}

public class UniversitySystem {
    public static void main(String[] args) {
        System.out.println("--- University Registration Demo (Upcasting) ---");
        
        // 1. Create a Student object
        Student alice = new Student("Alice", 20, "alice@uni.edu", "CS2021", "Computer Science");
        
        // 2. Upcast Student to a Person reference. This is an implicit cast.
        Person personRef = alice; 
        
        System.out.println("\nCalling methods through Person reference:");
        // 3. Call methods defined in the Person class. This works perfectly.
        personRef.introduce();
        personRef.getContactInfo();

        // 5. Accessing fields from the superclass is also allowed.
        System.out.println("Accessing name field: " + personRef.name);

        // 4. Try calling a method specific to the Student class.
        // personRef.attendLecture(); // This line will cause a COMPILE ERROR.
        
        System.out.println("\n// 6. Explanation: Upcasting is safe because a Student 'is-a' Person.");
        System.out.println("// However, the compiler only allows you to call methods known to the reference type (Person).");
        System.out.println("// It doesn't know about 'attendLecture()' because that method doesn't exist in the Person class.");
    }
}