package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.MineSite;
import com.minelog.util.HibernateUtil;

public class MineSiteDao {

    public void save(MineSite mine) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(mine);
        tx.commit();
        s.close();
    }

    public void updateStatus(int mineId, String status) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        MineSite mine = s.get(MineSite.class, mineId);
        if (mine != null) {
            mine.setStatus(status);
            s.merge(mine);
        }
        tx.commit();
        s.close();
    }
}
