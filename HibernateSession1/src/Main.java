import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args){

                SessionFactory sessionFactory = new Configuration()
                        .configure("hibernate-config.xml")
                        .addAnnotatedClass(dummy.class)
                        .buildSessionFactory();

                Session session = sessionFactory.getCurrentSession();
                dummy dummy1 = new dummy(3,"Ali","Ahmed");

                session.beginTransaction();
                session.save(dummy1);
                session.getTransaction().commit();

            }
        }


