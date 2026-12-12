package gtf.controller;

import gtf.domain.Package;
import gtf.domain.Delivery;

import gtf.domain.Batch;
import gtf.domain.HarvestedTray;
import gtf.domain.Shelf;
import gtf.dataaccess.BatchDA;
import gtf.dataaccess.PackageDA;
import gtf.dataaccess.ShelfDA;
import java.io.*;
import java.util.*;

/**
 * @author Nader Fayed
 */
public class TracePackageHandler {

    /**
     * Default constructor
     */
    public TracePackageHandler() {
    }








    /**
     * @param code 
     * @return
     */
    public List<Package> trace(String code) {
        List<Package> packages = new ArrayList<>();
        Package aPackage = new PackageDA().findByCode(code);
        if (aPackage != null) {
            packages.add(aPackage);
        } else {
            Batch aBatch = new BatchDA().findByCode(code);
            if (aBatch == null) {
                Shelf aShelf = new ShelfDA().findByCode(code);
                aBatch = aShelf == null ? null : aShelf.getBatch();
            }
            if (aBatch != null) packages.addAll(aBatch.getPackages());
        }
        for (Package p : packages) {            // GTF FS 02: a trace is complete or it is not shown; nothing partial
            boolean complete = true;
            for (HarvestedTray tray : p.getOrigin()) {
                Batch b = tray.getBatch();
                complete &= b != null && !b.getShelves().isEmpty() && b.getRecipeVersion() != null;
            }
            Delivery d = p.getDelivery();      // a package not yet shipped has no delivery; one that shipped must name its recipient
            complete &= d == null || d.getRecipient() != null;
            if (!complete) throw new IllegalStateException("The records of " + code + " are incomplete; no partial result is shown.");
        }
        return packages;
    }

    /**
     * @param packages 
     * @return
     */
    public List<Delivery> buildRecallList(List<Package> packages) {
        List<Delivery> deliveries = new ArrayList<>();
        for (Package p : packages) {
            Delivery d = p.getDelivery();
            if (d != null && d.getRecipient() != null && !deliveries.contains(d)) deliveries.add(d);
        }
        return deliveries;
    }

}