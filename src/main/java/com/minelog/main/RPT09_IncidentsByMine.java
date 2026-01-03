package com.minelog.main;

import java.util.Scanner;
import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.SafetyIncident;

public class RPT09_IncidentsByMine {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        int mid = sc.nextInt();

        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from SafetyIncident where mineId=:m", SafetyIncident.class)
         .setParameter("m", mid)
         .list()
         .forEach(i ->
            System.out.println(i.getIncidentId()+" "+i.getStatus())
         );
        s.close();
    }
}
