package com.minelog.main;

import java.util.Scanner;
import org.hibernate.Session;
import com.minelog.util.HibernateUtil;
import com.minelog.entity.Worker;

public class RPT03_WorkersByMine {

    public static void execute() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mine ID: ");
        int mid = sc.nextInt();

        Session s = HibernateUtil.getSessionFactory().openSession();
        s.createQuery("from Worker where mineId = :m", Worker.class)
         .setParameter("m", mid)
         .list()
         .forEach(w ->
             System.out.println(
                 w.getWorkerId() + " | " +
                 w.getName() + " | " +
                 w.getRole()
             )
         );
        s.close();
    }
}
