package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.ProductionLog;
import com.minelog.util.HibernateUtil;

public class ProductionLogDao {

    public void save(ProductionLog p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(p);
        tx.commit();
        s.close();
    }
}
