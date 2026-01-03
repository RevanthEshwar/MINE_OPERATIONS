package com.minelog.main;

import java.util.Scanner;
import com.minelog.dao.MineSiteDao;

public class UC02_UpdateMineStatus {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mine ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("New Status: ");
        String status = sc.nextLine();

        new MineSiteDao().updateStatus(id, status);
        System.out.println("Mine status updated");
    }
}
