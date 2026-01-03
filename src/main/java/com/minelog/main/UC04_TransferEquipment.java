package com.minelog.main;

import java.util.Scanner;
import com.minelog.dao.EquipmentDao;

public class UC04_TransferEquipment {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Equipment ID: ");
        int eid = sc.nextInt();
        System.out.print("New Mine ID: ");
        int mid = sc.nextInt();

        new EquipmentDao().transferEquipment(eid, mid);
        System.out.println("Equipment transferred");
    }
}
