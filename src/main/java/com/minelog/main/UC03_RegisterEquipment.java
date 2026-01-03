package com.minelog.main;

import java.util.Scanner;
import java.sql.Date;
import com.minelog.dao.EquipmentDao;
import com.minelog.entity.Equipment;

public class UC03_RegisterEquipment {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        Equipment e = new Equipment();

        System.out.print("Equipment ID: ");
        e.setEquipmentId(sc.nextInt());
        System.out.print("Mine ID: ");
        e.setMineId(sc.nextInt()); sc.nextLine();
        System.out.print("Name: ");
        e.setName(sc.nextLine());
        System.out.print("Type: ");
        e.setType(sc.nextLine());
        System.out.print("Status: ");
        e.setStatus(sc.nextLine());
        System.out.print("Purchase Date (yyyy-mm-dd): ");
        e.setPurchaseDate(Date.valueOf(sc.next()));

        new EquipmentDao().save(e);
        System.out.println("Equipment registered");
    }
}
