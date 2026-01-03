package com.minelog.main;

import java.util.Scanner;
import java.sql.Date;
import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.ShiftLog;

public class RPT04_ShiftsByDate {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        Date d = Date.valueOf(sc.next());

        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from ShiftLog where shiftDate=:d", ShiftLog.class)
         .setParameter("d", d)
         .list()
         .forEach(sh -> System.out.println(sh.getShiftId()+" "+sh.getShiftType()));
        s.close();
    }
}
