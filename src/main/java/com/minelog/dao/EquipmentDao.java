package com.minelog.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.minelog.entity.Equipment;
import com.minelog.util.HibernateUtil;

public class EquipmentDao {

    public void save(Equipment e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(e);
        tx.commit();
        s.close();
    }

    public void transferEquipment(int equipmentId, int newMineId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Equipment e = s.get(Equipment.class, equipmentId);
        if (e != null) {
            e.setMineId(newMineId);
            s.merge(e);
        }
        tx.commit();
        s.close();
    }
}
