package com.minelog.main;

import java.util.Scanner;
import java.sql.Date;
import com.minelog.dao.ShiftLogDao;
import com.minelog.entity.ShiftLog;

public class UC06_CreateShift {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        ShiftLog s = new ShiftLog();

        System.out.print("Shift ID: ");
        s.setShiftId(sc.nextInt());
        System.out.print("Mine ID: ");
        s.setMineId(sc.nextInt());
        System.out.print("Shift Date (yyyy-mm-dd): ");
        s.setShiftDate(Date.valueOf(sc.next()));
        System.out.print("Shift Type: ");
        s.setShiftType(sc.next());
        System.out.print("Supervisor ID: ");
        s.setSupervisorId(sc.nextInt());

        new ShiftLogDao().save(s);
        System.out.println("Shift created");
    }
}
