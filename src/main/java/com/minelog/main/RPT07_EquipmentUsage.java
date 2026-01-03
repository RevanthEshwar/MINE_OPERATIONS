package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.EquipmentUsage;

public class RPT07_EquipmentUsage {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from EquipmentUsage", EquipmentUsage.class)
         .list()
         .forEach(u ->
            System.out.println(u.getEquipmentId()+" "+u.getRunningHours())
         );
        s.close();
    }
}
