package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;

public class RPT05_DailyProduction {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery(
            "select mineId, logDate, sum(tonnes) from ProductionLog group by mineId, logDate",
            Object[].class
        ).list().forEach(r ->
            System.out.println("Mine:"+r[0]+" Date:"+r[1]+" Tonnes:"+r[2])
        );
        s.close();
    }
}
