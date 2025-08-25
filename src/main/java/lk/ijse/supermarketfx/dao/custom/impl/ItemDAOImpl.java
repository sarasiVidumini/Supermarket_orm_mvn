package lk.ijse.supermarketfx.dao.custom.impl;

import lk.ijse.supermarketfx.config.FactoryConfiguration;
import lk.ijse.supermarketfx.dao.SQLUtil;
import lk.ijse.supermarketfx.dao.custom.ItemDAO;
import lk.ijse.supermarketfx.entity.Item;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 7/1/2025 12:43 PM
 * Project: Supermarket-layered
 * --------------------------------------------
 **/

public class ItemDAOImpl implements ItemDAO {

    private final FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();

    @Override
    public List<Item> getAll() {
        Session session = factoryConfiguration.getSession();
        List<Item> items = session.createQuery("from Item" , Item.class).list();
        session.close();
        return items;
    }

    @Override
    public String getLastId() {
        Session session = factoryConfiguration.getSession();
        String lastId = session.createQuery("SELECT i.id FROM Item i ORDER BY i.id DESC " , String.class).setMaxResults(1).uniqueResult();
        session.close();
        return lastId;
    }

    @Override
    public boolean save(Item item) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            session.save(item);
            transaction.commit();
            return true;
        }catch (Exception e) {
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }

    }

    @Override
    public boolean update(Item item) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            session.update(item);
            transaction.commit();
            return true;
        }catch (Exception e) {
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(String id) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            session.delete(session.load(Item.class, id));
            transaction.commit();
            return true;
        }catch (Exception e) {
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public List<String> getAllIds() {
        Session session = factoryConfiguration.getSession();
        List<String> ids = session.createQuery("SELECT i.id FROM Item i" , String.class).list();
        session.close();
        return ids;
    }

    @Override
    public Optional<Item> findById(String id) {
        Session session = factoryConfiguration.getSession();
        Item item = session.get(Item.class, id);
        session.close();
        return Optional.ofNullable(item);
    }

    @Override
    public boolean reduceQuantity(String id, int qty) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();
        try {
            String hql = "UPDATE Item i SET i.quantity = i.quantity - :qty where i.id = :id";
            int updated = session.createQuery(hql).setParameter("quantity", qty).setParameter("id", id).executeUpdate();
            transaction.commit();
            return updated > 0;
        }catch (Exception e) {
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }
    }
}
