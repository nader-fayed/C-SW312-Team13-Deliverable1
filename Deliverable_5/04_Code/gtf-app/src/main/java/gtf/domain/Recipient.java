package gtf.domain;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public abstract class Recipient {

    /**
     * Default constructor
     */
    public Recipient() {
    }

    /**
     * 
     */
    private int recipientNo;

    /**
     * 
     */
    private String name;

    /**
     * 
     */
    private String phone;

    /**
     * 
     */
    private String email;

    /**
     * 
     */
    private String address;



    // ---- implementation (not in the design class diagram: constructors, get/set, helpers) ----

    public int getRecipientNo() {
        return recipientNo;
    }

    public void setRecipientNo(int recipientNo) {
        this.recipientNo = recipientNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}
