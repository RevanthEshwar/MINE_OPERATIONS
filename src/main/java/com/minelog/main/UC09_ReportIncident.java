package com.minelog.main;

import java.util.Scanner;
import java.sql.Date;
import com.minelog.dao.SafetyIncidentDao;
import com.minelog.entity.SafetyIncident;

public class UC09_ReportIncident {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        SafetyIncident i = new SafetyIncident();

        System.out.print("Incident ID: ");
        i.setIncidentId(sc.nextInt());
        System.out.print("Mine ID: ");
        i.setMineId(sc.nextInt());
        System.out.print("Equipment ID (0 if none): ");
        int eid = sc.nextInt();
        i.setEquipmentId(eid == 0 ? null : eid);
        System.out.print("Worker ID (0 if none): ");
        int wid = sc.nextInt();
        i.setWorkerId(wid == 0 ? null : wid);
        System.out.print("Date (yyyy-mm-dd): ");
        i.setIncidentDate(Date.valueOf(sc.next()));
        sc.nextLine();
        System.out.print("Type: ");
        i.setType(sc.nextLine());
        System.out.print("Severity: ");
        i.setSeverity(sc.nextInt());
        System.out.print("Cost: ");
        i.setCost(sc.nextDouble());
        i.setStatus("OPEN");

        new SafetyIncidentDao().save(i);
        System.out.println("Incident reported");
    }
}
