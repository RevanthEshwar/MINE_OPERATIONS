package com.minelog.main;

import java.util.Scanner;
import com.minelog.dao.WorkerDao;
import com.minelog.entity.Worker;

public class UC05_RegisterWorker {
    public static void execute() {
        Scanner sc = new Scanner(System.in);
        Worker w = new Worker();

        System.out.print("Worker ID: ");
        w.setWorkerId(sc.nextInt());
        System.out.print("Mine ID: ");
        w.setMineId(sc.nextInt()); sc.nextLine();
        System.out.print("Name: ");
        w.setName(sc.nextLine());
        System.out.print("Role: ");
        w.setRole(sc.nextLine());
        System.out.print("Phone: ");
        w.setPhone(sc.nextLine());

        new WorkerDao().save(w);
        System.out.println("Worker registered");
    }
}
