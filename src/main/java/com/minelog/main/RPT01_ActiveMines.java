package com.minelog.main;

import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.MineSite;
import java.util.List;

public class RPT01_ActiveMines {
    public static void execute() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<MineSite> list =
            s.createQuery("from MineSite where status='ACTIVE'", MineSite.class).list();
        list.forEach(m -> System.out.println(m.getMineId()+" "+m.getName()));
        s.close();
    }
}

