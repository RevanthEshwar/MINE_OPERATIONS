package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.ShiftLog;
import com.minelog.util.HibernateUtil;

public class ShiftLogDao {

    public void save(ShiftLog sft) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(sft);
        tx.commit();
        s.close();
    }
}
