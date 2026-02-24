import java.io.*;

// Student class must implement Serializable
class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class SerializationExample {

    public static void main(String[] args) {

        // Create object
        Student s1 = new Student(101, "Ravi", 88.5);

        // ------------------ Serialization ------------------
        try {
            FileOutputStream fos = new FileOutputStream("student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);   // Write object to file
            oos.close();
            fos.close();

            System.out.println("Object serialized successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // ------------------ Deserialization ------------------
        try {
            FileInputStream fis = new FileInputStream("student.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student s2 = (Student) ois.readObject();   // Read object
            ois.close();
            fis.close();

            System.out.println("\nObject deserialized successfully.");
            s2.display();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
