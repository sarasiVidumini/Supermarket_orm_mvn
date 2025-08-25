package lk.ijse.supermarketfx.config;

import lk.ijse.supermarketfx.entity.Customer;
import lk.ijse.supermarketfx.entity.Item;
import lk.ijse.supermarketfx.entity.Order;
import lk.ijse.supermarketfx.entity.OrderDetail;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FactoryConfiguration {
    public static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    private FactoryConfiguration() {

//        Starting Boostrap
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");//xml load and configuration load

//        Identify Entity Classes
        cfg.addAnnotatedClass(Customer.class);
        cfg.addAnnotatedClass(Item.class);
        cfg.addAnnotatedClass(Order.class);
        cfg.addAnnotatedClass(OrderDetail.class);

//        Create Session Factory
        sessionFactory = cfg.buildSessionFactory();

    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ? factoryConfiguration = new FactoryConfiguration():factoryConfiguration;
    }

    public Session getSession() {
        Session session = sessionFactory.openSession();
        return session;
    }

}
