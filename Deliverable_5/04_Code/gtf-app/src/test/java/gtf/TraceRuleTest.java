package gtf;

import static org.junit.jupiter.api.Assertions.*;

import gtf.controller.TracePackageHandler;
import gtf.domain.Delivery;
import gtf.domain.Package;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * UC-19 against the GreenTowerFarms database loaded by setup_db.bat (integrated authentication).
 * @author Nader Fayed
 */
class TraceRuleTest {

    private final TracePackageHandler handler = new TracePackageHandler();

    @Test
    void unknownCodeGivesNothingPartial() {
        assertTrue(handler.trace("P-0815-099").isEmpty());
    }

    @Test
    void packageCodeTracesToShelfBatchVersionAndRecipient() {
        List<Package> found = handler.trace("P-0815-031");
        assertEquals(1, found.size());
        Package p = found.get(0);
        assertEquals("L-0815", p.getOrigin().get(0).getBatch().getBatchCode());
        assertEquals(3, p.getOrigin().get(0).getBatch().getRecipeVersion().getVersionNo());
        assertEquals("R3-S12", p.getOrigin().get(0).getBatch().getShelves().get(0).getShelfCode());
        assertEquals("Chef Tarek Anwar's restaurant", p.getDelivery().getRecipient().getName());
    }

    @Test
    void batchAndShelfCodesFindTheSamePackages() {
        assertEquals(2, handler.trace("L-0815").size());
        assertEquals(2, handler.trace("R3-S12").size());
    }

    @Test
    void recallListHasEachRecipientOnce() {
        List<Delivery> recall = handler.buildRecallList(handler.trace("L-0815"));
        assertEquals(2, recall.size());
    }
}
