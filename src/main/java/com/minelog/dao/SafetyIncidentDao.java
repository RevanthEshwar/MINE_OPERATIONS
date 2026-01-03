package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.SafetyIncident;
import com.minelog.util.HibernateUtil;

public class SafetyIncidentDao {

    public void save(SafetyIncident si) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(si);
        tx.commit();
        s.close();
    }

    public void closeIncident(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        SafetyIncident si = s.get(SafetyIncident.class, id);
        if (si != null && "OPEN".equalsIgnoreCase(si.getStatus())) {
            si.setStatus("CLOSED");
            s.merge(si);
        }
        tx.commit();
        s.close();
    }
}
