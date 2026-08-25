import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class Main {
    public static void main(String[] args){

                SessionFactory sessionFactory = new Configuration()
                        .configure("hibernate-config.xml")
                        .addAnnotatedClass(Person.class)
                        .addAnnotatedClass(Passport.class)
                        .buildSessionFactory();

                Session session = sessionFactory.getCurrentSession();

                Person person = new Person("Eslam","Ahmed",new Date(2007,4,24));
                Passport passport = new Passport(person,"ABC18E");

                session.beginTransaction();
                session.save(person);
                session.save(passport);
                session.getTransaction().commit();








//           Person person = session.get(Person.class,12);
//        System.out.println(person);
//        System.out.println(person.getPassport());



    }
        }


