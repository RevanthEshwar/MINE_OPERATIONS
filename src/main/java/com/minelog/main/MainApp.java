package com.minelog.main;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========== MineOps Lite ==========");
            System.out.println("1.  UC01 Register Mine Site");
            System.out.println("2.  UC02 Update Mine Status");
            System.out.println("3.  UC03 Register Equipment");
            System.out.println("4.  UC04 Transfer Equipment");
            System.out.println("5.  UC05 Register Worker");
            System.out.println("6.  UC06 Create Shift Log");
            System.out.println("7.  UC07 Record Production");
            System.out.println("8.  UC08 Record Equipment Usage");
            System.out.println("9.  UC09 Report Safety Incident");
            System.out.println("10. UC10 Close Safety Incident");

            System.out.println("----- REPORTS (RPT) -----");
            System.out.println("11. RPT01 Active Mines");
            System.out.println("12. RPT02 Equipment By Mine");
            System.out.println("13. RPT03 Workers By Mine");
            System.out.println("14. RPT04 Shifts By Date");
            System.out.println("15. RPT05 Daily Production");
            System.out.println("16. RPT06 Total Production By Mine");
            System.out.println("17. RPT07 Equipment Usage Report");
            System.out.println("18. RPT08 Breakdown Report");
            System.out.println("19. RPT09 Incidents By Mine");
            System.out.println("20. RPT10 Open Incidents");
            System.out.println("21. RPT11 Incident Cost Summary");
            System.out.println("22. RPT12 Incident Count By Mine");

            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            // CRUD USE CASES
            case 1:
                UC01_RegisterMine.execute();
                break;
            case 2:
                UC02_UpdateMineStatus.execute();
                break;
            case 3:
                UC03_RegisterEquipment.execute();
                break;
            case 4:
                UC04_TransferEquipment.execute();
                break;
            case 5:
                UC05_RegisterWorker.execute();
                break;
            case 6:
                UC06_CreateShift.execute();
                break;
            case 7:
                UC07_RecordProduction.execute();
                break;
            case 8:
                UC08_RecordEquipmentUsage.execute();
                break;
            case 9:
                UC09_ReportIncident.execute();
                break;
            case 10:
                UC10_CloseIncident.execute();
                break;

            // RPT CASES
            case 11:
                RPT01_ActiveMines.execute();
                break;
            case 12:
                RPT02_EquipmentByMine.execute();
                break;
            case 13:
                RPT03_WorkersByMine.execute();
                break;
            case 14:
                RPT04_ShiftsByDate.execute();
                break;
            case 15:
                RPT05_DailyProduction.execute();
                break;
            case 16:
                RPT06_TotalProduction.execute();
                break;
            case 17:
                RPT07_EquipmentUsage.execute();
                break;
            case 18:
                RPT08_BreakdownReport.execute();
                break;
            case 19:
                RPT09_IncidentsByMine.execute();
                break;
            case 20:
                RPT10_OpenIncidents.execute();
                break;
            case 21:
                RPT11_IncidentCostSummary.execute();
                break;
            case 22:
                RPT12_IncidentCountByMine.execute();
                break;

            case 0:
                System.out.println("Application closed.");
                sc.close();
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        }
    }
}
