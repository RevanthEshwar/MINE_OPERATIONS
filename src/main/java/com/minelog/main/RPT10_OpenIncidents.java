package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.SafetyIncident;

public class RPT10_OpenIncidents {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from SafetyIncident where status='OPEN'", SafetyIncident.class)
         .list()
         .forEach(i ->
            System.out.println(i.getIncidentId()+" "+i.getCost())
         );
        s.close();
    }
}
