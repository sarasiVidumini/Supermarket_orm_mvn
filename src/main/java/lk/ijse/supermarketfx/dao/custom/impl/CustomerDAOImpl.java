package lk.ijse.supermarketfx.dao.custom.impl;

import lk.ijse.supermarketfx.config.FactoryConfiguration;
import lk.ijse.supermarketfx.dao.SQLUtil;
import lk.ijse.supermarketfx.dao.custom.CustomerDAO;
import lk.ijse.supermarketfx.dto.CustomerDTO;
import lk.ijse.supermarketfx.entity.Customer;
import lk.ijse.supermarketfx.util.CrudUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class CustomerDAOImpl implements CustomerDAO {
    private final FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();


    @Override
    public List<Customer> getAll() throws SQLException {

        Session session = factoryConfiguration.getSession();
        List<Customer> list = session.createQuery("from Customer").list();
        session.close();
        return list;
    }

    @Override
    public String getLastId() throws SQLException {

        Session session = factoryConfiguration.getSession();
        String lastId = session.createQuery("SELECT c.id FROM Customer c ORDER BY c.id DESC ",
                String.class).
                setMaxResults(1).uniqueResult();
                session.close();
                return lastId;
    }

    @Override
    public boolean save(Customer customer) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            session.save(customer);
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean update(Customer customer) throws SQLException {
       Session session = factoryConfiguration.getSession();
       Transaction transaction = session.beginTransaction();

       try {
           session.update(customer);
           transaction.commit();
           return true;
       }catch (Exception e){
           transaction.rollback();
           return false;

       }finally {
           session.close();
       }
    }

    @Override
    public boolean delete(String id) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            session.delete(findById(id).get());
            transaction.commit();
            return true;
        }catch (Exception e){
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public List<String> getAllIds() throws SQLException {
       Session session = factoryConfiguration.getSession();
       List<String> ids = session.createQuery("SELECT c.id FROM Customer c",
                String.class).list();
                session.close();
                return ids;
    }

    @Override
    public Optional<Customer> findById(String id) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Customer customer = session.get(Customer.class, id);
        session.close();
        return Optional.ofNullable(customer);
    }

    @Override
    public List<Customer> search(String text) throws SQLException {
        Session session = factoryConfiguration.getSession();
        String hql = "FROM Customer "+
                    "WHERE id LIKE :text OR name LIKE :text OR nic LIKE :text OR email LIKE :text OR phone LIKE :text ";


        List<Customer> list = session.createQuery(hql, Customer.class).setParameter("text", "%"+text+"%").list();
        session.close();
        return list;
    }

    @Override
    public Optional<Customer> findCustomerByNic(String nic) throws SQLException {

        Session session = factoryConfiguration.getSession();
        String hql = "FROM Customer c WHERE c.nic LIKE :nic";
        Customer customer = session.createQuery(hql, Customer.class).setParameter("nic", nic).uniqueResult();
        session.close();
        return Optional.ofNullable(customer);
    }

    @Override
    public boolean existsCustomerByPhoneNumber(String phoneNumber) throws SQLException {

        Session session = factoryConfiguration.getSession();
        String hql = "SELECT count(c) FROM Customer c WHERE c.phone =:phone";
        Long count = session.createQuery(hql, Long.class).setParameter("phone", phoneNumber).uniqueResult();
        session.close();
        return count != null && count > 0;
    }
}
