package com.minelog.main;

import java.util.Scanner;
import com.minelog.dao.SafetyIncidentDao;

public class UC10_CloseIncident {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Incident ID: ");
        int id = sc.nextInt();

        new SafetyIncidentDao().closeIncident(id);
        System.out.println("Incident closed");
    }
}

