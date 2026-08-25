import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class Main {
 public static void main(String[] args) {

     SessionFactory sessionFactory = new Configuration()
             .configure("hibernate-config.xml")
             .addAnnotatedClass(Student.class)
             .addAnnotatedClass(Course.class)
             .buildSessionFactory();

     Session session = sessionFactory.getCurrentSession();

     try {

         session.beginTransaction();

         List<Student> students = new ArrayList<>();
         students.add(new Student("Eslam","Ahmed",null));
         students.add(new Student("Ail","Gamal",null));
         students.add(new Student("Abdo","salah",null));

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Math"));
        courses.add(new Course("oop"));
        courses.add(new Course("cs"));


        for (Course course : courses){
            session.save(course);
        }
        for (Student student : students){
            student.setCourses(courses);
            session.save(student);
        }
        session.getTransaction().commit();

     } catch (RuntimeException ex) {
         ex.printStackTrace();
     }
     finally {
         session.close();
     }
    }
}
