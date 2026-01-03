package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.EquipmentUsage;
import com.minelog.util.HibernateUtil;

public class EquipmentUsageDao {

    public void save(EquipmentUsage u) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(u);
        tx.commit();
        s.close();
    }
}
