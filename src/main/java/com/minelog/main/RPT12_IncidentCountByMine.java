package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;

public class RPT12_IncidentCountByMine {

    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery(
            "select mineId, count(incidentId) from SafetyIncident group by mineId",
            Object[].class
        ).list().forEach(r ->
            System.out.println("Mine ID: " + r[0] + " | Incident Count: " + r[1])
        );

        s.close();
    }
}
