import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        Student s1 = new Student();
//
//        s1.setsAge(30);
//        s1.setsName("Ashish");
//        s1.setRollNo(6);

//        Student s2 = null;

//        Configuration configuration = new Configuration();
//        configuration.addAnnotatedClass(Student.class);
//        configuration.configure();

//        SessionFactory sessionFactory = new Configuration()
//                .addAnnotatedClass(Student.class)
//                .configure().buildSessionFactory();//configuration.buildSessionFactory();

//        Laptop l1 = new Laptop();
//        l1.setLid(104);
//        l1.setBrand("Asus");
//        l1.setModel("Briz");
//        l1.setRam(32);

//        Laptop l2 = new Laptop();
//        l2.setLid(102);
//        l2.setBrand("Dell");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Laptop l3 = new Laptop();
//        l3.setLid(103);
//        l3.setBrand("Apple");
//        l3.setModel("MacBook Air");
//        l3.setRam(8);
//
//        Alien a1 = new Alien();
//        a1.setAid(1);
//        a1.setAname("Alien_One");
//        a1.setTech("RAM");
//
//        Alien a2 = new Alien();
//        a2.setAid(2);
//        a1.setAname("Alien_Two");
//        a1.setTech("Python");

//        Alien a3 = new Alien();
//        a3.setAid(3);
//        a3.setAname("Alien_Three");
//        a3.setTech("AI");

//        a1.setLaptop(Arrays.asList(l1, l2));
//        a2.setLaptop(Arrays.asList(l3));
//        a3.setLaptop(List.of(l1));

//        SessionFactory sessionFactory = new Configuration()
//                .addAnnotatedClass(Alien.class)
//                .addAnnotatedClass(Laptop.class)
//                .configure().buildSessionFactory();
//
//
//        Session session = sessionFactory.openSession();

//        Transaction transaction = session.beginTransaction();

//        session.persist(s1); // To save data to DB

//        session.merge(s1); // To update data into DB

//        session.persist(l1);
//        session.persist(l2);
//        session.persist(l3);
//
//        session.persist(a1);
//        session.persist(a2);
//        session.persist(a3);

//        transaction.commit();
//
//        System.out.println(s1);

//        s2 = session.get(Student.class, 4);  // To fetch data from DB
//
//        System.out.println(s2);

//        Alien a5 = session.get(Alien.class, 1);

//        System.out.println(a5);

        //Select * from laptop where ram = 32 -> sql
        //from laptop where ram = 32 -> hql
//        String brand = "Asus";

//        Query query = session.createQuery("from Laptop where ram = 32 and brand like 'Asus'", Laptop.class);
//        Query query = session.createQuery("select brand, model from Laptop where brand like ?1");
//        query.setParameter(1, brand);
//        List<String> laptops = query.getResultList();
//        List<Object[]> laptops = query.getResultList();
//        System.out.println(laptops);
//        Laptop laptopDetails = session.get(Laptop.class, 103);
//        System.out.println(laptopDetails);

//        for(Object[] data : laptops) {
//            System.out.println(data[0] + " " + data[1]);
//        }
//
//        session.close();

//        Session session1 = sessionFactory.openSession();

//        Alien a5 = session1.get(Alien.class, 1);
//        System.out.println(a5);

//        session1.close();
//        sessionFactory.close();

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Laptop.class)
                .addAnnotatedClass(Alien.class)
                .configure().buildSessionFactory();

        Session session = sf.openSession();

        Laptop l1 = session.get(Laptop.class, 102);
        System.out.println(l1);
        session.close();

        Session session1 = sf.openSession();

        Laptop l2 = session1.get(Laptop.class, 102);
        System.out.println(l2);

        session1.close();
        sf.close();
    }
}
