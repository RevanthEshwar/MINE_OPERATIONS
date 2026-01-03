package com.minelog.main;
import java.util.Scanner;
import java.sql.Date;
import com.minelog.dao.ProductionLogDao;
import com.minelog.entity.ProductionLog;

public class UC07_RecordProduction {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        ProductionLog p = new ProductionLog();

        System.out.print("Prod ID: ");
        p.setProdId(sc.nextInt());
        System.out.print("Mine ID: ");
        p.setMineId(sc.nextInt());
        System.out.print("Shift ID (0 if none): ");
        int sid = sc.nextInt();
        p.setShiftId(sid == 0 ? null : sid);
        System.out.print("Date (yyyy-mm-dd): ");
        p.setLogDate(Date.valueOf(sc.next()));
        System.out.print("Tonnes: ");
        p.setTonnes(sc.nextDouble());
        System.out.print("Grade: ");
        p.setGrade(sc.nextDouble());

        new ProductionLogDao().save(p);
        System.out.println("Production recorded");
    }
}

