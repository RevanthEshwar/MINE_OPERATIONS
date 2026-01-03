package com.minelog.entity;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "shift_log")
public class ShiftLog {

    @Id
    @Column(name = "shift_id")
    private int shiftId;

    @Column(name = "mine_id")
    private int mineId;

    @Column(name = "shift_date")
    private Date shiftDate;

    @Column(name = "shift_type")
    private String shiftType;

    @Column(name = "supervisor_id")
    private int supervisorId;

    public int getShiftId() { return shiftId; }
    public void setShiftId(int shiftId) { this.shiftId = shiftId; }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public Date getShiftDate() { return shiftDate; }
    public void setShiftDate(Date shiftDate) { this.shiftDate = shiftDate; }

    public String getShiftType() { return shiftType; }
    public void setShiftType(String shiftType) { this.shiftType = shiftType; }

    public int getSupervisorId() { return supervisorId; }
    public void setSupervisorId(int supervisorId) { this.supervisorId = supervisorId; }
}
