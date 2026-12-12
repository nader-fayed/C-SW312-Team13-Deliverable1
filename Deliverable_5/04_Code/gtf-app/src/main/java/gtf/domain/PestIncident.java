package gtf.domain;

import java.time.LocalDateTime;

import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class PestIncident {

    /**
     * Default constructor
     */
    public PestIncident() {
    }

    /**
     * 
     */
    private int incidentNo;

    /**
     * 
     */
    private LocalDateTime detectedAt;

    /**
     * 
     */
    private String source;

    /**
     * 
     */
    private String finding;

    /**
     * 
     */
    private String decision;

    /**
     * 
     */
    private String treatmentUsed;

    /**
     * 
     */
    private LocalDateTime decidedAt;


    /**
     * @param decision 
     * @param treatmentUsed
     */
    public void recordDecision(String decision, String treatmentUsed) {
        // TODO implement here
    }

}