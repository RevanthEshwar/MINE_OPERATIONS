package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.EquipmentUsage;

public class RPT08_BreakdownReport {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from EquipmentUsage where breakdown='Y'", EquipmentUsage.class)
         .list()
         .forEach(u ->
            System.out.println(u.getEquipmentId()+" "+u.getDowntimeHours())
         );
        s.close();
    }
}
