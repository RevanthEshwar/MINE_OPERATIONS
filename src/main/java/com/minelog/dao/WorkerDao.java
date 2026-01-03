package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.Worker;
import com.minelog.util.HibernateUtil;

public class WorkerDao {

    public void save(Worker w) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(w);
        tx.commit();
        s.close();
    }
}
