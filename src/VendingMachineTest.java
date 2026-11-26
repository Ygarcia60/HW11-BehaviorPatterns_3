
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VendingMachineTest {

    @Test
    public void snackStoresDetails() {
        Snack snack = new Snack("Coke", 1.50, 3);

        assertEquals("Coke", snack.getName());
        assertEquals(1.50, snack.getPrice(), 0.001);
        assertEquals(3, snack.getQuantity());
    }

    @Test
    public void takeOneReducedQuantity() {
        Snack snack = new Snack("Snickers", 2.00, 1);
        assertTrue(snack.takeOne());
        assertEquals(0, snack.getQuantity());
    }
    @Test
    void emptySnackCannotBeTaken() {
        Snack snack = new Snack("Snickers", 2.00, 0);
        assertFalse(snack.takeOne());
        assertEquals(0,snack.getQuantity());
    }
}
