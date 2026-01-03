package com.minelog.main;

import java.util.Scanner;
import com.minelog.dao.MineSiteDao;
import com.minelog.entity.MineSite;

public class UC01_RegisterMine {

    public static void execute() {
        Scanner sc = new Scanner(System.in);
        MineSiteDao dao = new MineSiteDao();
        MineSite m = new MineSite();

        System.out.print("Mine ID: ");
        m.setMineId(sc.nextInt());
        sc.nextLine();

        System.out.print("Name: ");
        m.setName(sc.nextLine());

        System.out.print("Location: ");
        m.setLocation(sc.nextLine());

        System.out.print("Status: ");
        m.setStatus(sc.nextLine());

        dao.save(m);
        System.out.println("Mine registered successfully!");
    }
}
