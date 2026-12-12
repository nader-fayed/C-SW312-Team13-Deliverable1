package gtf.domain;

import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class HarvestedTray {

    /**
     * Default constructor
     */
    public HarvestedTray() {
    }

    /**
     * 
     */
    private String trayCode;

    /**
     * 
     */
    private LocalDateTime harvestedAt;

    /**
     * 
     */
    private double weightKg;

    /**
     * 
     */
    private String grade;

    /**
     * 
     */
    private String allocation;



    /**
     * 
     */
    public Employee employee;

    /**
     * 
     */
    public HygieneCheck hygieneCheck;

    /**
     * 
     */
    public Package aPackage;

    /**
     * 
     */
    public Batch batch;

    /**
     * @return
     */
    public Batch getBatch() {
        return batch;
    }

    /**
     * @return
     */
    public Package getPackage() {
        return aPackage;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public String getTrayCode() {
        return trayCode;
    }

    public void setTrayCode(String trayCode) {
        this.trayCode = trayCode;
    }

    public LocalDateTime getHarvestedAt() {
        return harvestedAt;
    }

    public void setHarvestedAt(LocalDateTime harvestedAt) {
        this.harvestedAt = harvestedAt;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getAllocation() {
        return allocation;
    }

    public void setAllocation(String allocation) {
        this.allocation = allocation;
    }

}
