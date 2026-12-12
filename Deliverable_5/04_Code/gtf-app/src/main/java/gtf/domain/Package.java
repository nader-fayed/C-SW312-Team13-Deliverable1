package gtf.domain;

import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class Package {

    /**
     * Default constructor
     */
    public Package() {
    }

    /**
     * 
     */
    private String packageCode;

    /**
     * 
     */
    private LocalDateTime packedAt;

    /**
     * 
     */
    private double coldRoomTempC;


    /**
     * 
     */
    public Delivery delivery;

    /**
     * 
     */
    public List<HarvestedTray> harvestedTrays;

    /**
     * @return
     */
    public List<HarvestedTray> getOrigin() {
        return harvestedTrays;
    }

    /**
     * @return
     */
    public Delivery getDelivery() {
        return delivery;
    }


    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public String getPackageCode() {
        return packageCode;
    }

    public void setPackageCode(String packageCode) {
        this.packageCode = packageCode;
    }

    public LocalDateTime getPackedAt() {
        return packedAt;
    }

    public void setPackedAt(LocalDateTime packedAt) {
        this.packedAt = packedAt;
    }

    public double getColdRoomTempC() {
        return coldRoomTempC;
    }

    public void setColdRoomTempC(double coldRoomTempC) {
        this.coldRoomTempC = coldRoomTempC;
    }

}
