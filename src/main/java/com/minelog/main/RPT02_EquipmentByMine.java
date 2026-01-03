package com.minelog.main;

import java.util.Scanner;
import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.Equipment;

public class RPT02_EquipmentByMine {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mine ID: ");
        int mid = sc.nextInt();

        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from Equipment where mineId=:m", Equipment.class)
         .setParameter("m", mid)
         .list()
         .forEach(e -> System.out.println(e.getEquipmentId()+" "+e.getName()));
        s.close();
    }
}
