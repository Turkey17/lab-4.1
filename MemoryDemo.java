class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ",age: " + age);
    }
}
public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student("Alice", 20);
        Student s2 = new Student("Bob", 22);

        s1.display();
        s2.display();

        s1 = null;   // Object becomes eligible for Garbage Collection

        System.gc(); // Request JVM to run Garbage Collector
    }
}