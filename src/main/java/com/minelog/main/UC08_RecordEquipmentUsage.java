package com.minelog.main;

import java.util.Scanner;
import java.sql.Date;
import com.minelog.dao.EquipmentUsageDao;
import com.minelog.entity.EquipmentUsage;

public class UC08_RecordEquipmentUsage {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        EquipmentUsage u = new EquipmentUsage();

        System.out.print("Usage ID: ");
        u.setUsageId(sc.nextInt());
        System.out.print("Mine ID: ");
        u.setMineId(sc.nextInt());
        System.out.print("Equipment ID: ");
        u.setEquipmentId(sc.nextInt());
        System.out.print("Date (yyyy-mm-dd): ");
        u.setUsageDate(Date.valueOf(sc.next()));
        System.out.print("Running Hours: ");
        u.setRunningHours(sc.nextDouble());
        System.out.print("Breakdown (Y/N): ");
        u.setBreakdown(sc.next());
        System.out.print("Downtime Hours: ");
        u.setDowntimeHours(sc.nextDouble());

        new EquipmentUsageDao().save(u);
        System.out.println("Usage recorded");
    }
}
