package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;

public class RPT06_TotalProduction {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery(
            "select mineId, sum(tonnes) from ProductionLog group by mineId",
            Object[].class
        ).list().forEach(r ->
            System.out.println("Mine:"+r[0]+" Total:"+r[1])
        );
        s.close();
    }
}

