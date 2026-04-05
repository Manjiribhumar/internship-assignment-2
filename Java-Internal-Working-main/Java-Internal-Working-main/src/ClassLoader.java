import java.lang.reflect.Method;
import java.net.URL;

public class ClassLoader {

    public static void main(String[] args) {


        //Initializing the student class in the heap memory
        Student student = new Student();

        Class c1 = student.getClass();
        Class c2 = student.getClass();

        System.out.println(c1 == c2);
        System.out.println(c1.equals(c2));
        System.out.println(c1.getName());
        System.out.println(c2.getName());


        Method m[] = student.getClass().getDeclaredMethods();
        for (Method m1 : m) {
            System.out.println(m1.getName());

        }

        System.out.println(String.class.getClassLoader());
        System.out.println(Student.class.getClassLoader());
        System.out.println(Student.class.getClassLoader().getClass().getClassLoader());
        URL url = String.class.getResource("String.class");
//
    }





}

class Student{
    String name;
    Long age;
    void setName(String name){
        this.name = name;
    }
    void setAge(Long age){
        this.age = age;

    }
    long getAge(){
        return age;
    }

    String getName(){
        return name;
    }
}