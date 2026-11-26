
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
    @Test
    void handlerDispenseMatchingSnack() {
        Snack coke = new Snack("Coke", 1.50, 2);
        SnackDispenseHandler handler = new SnackDispenseHandler(coke);

        assertTrue(handler.dispenseSnack("Coke", 1.50));
        assertEquals(1, coke.getQuantity());
    }
    @Test
    void handlerPassesRequestToNext() {
        Snack pepsi = new Snack("Pepsi", 1.50, 1);
        SnackDispenseHandler first = new SnackDispenseHandler(new Snack("Coke",1.50, 1));
        first.setNext(new SnackDispenseHandler(pepsi));

        assertTrue(first.dispenseSnack("Pepsi", 1.50));
        assertEquals(0, pepsi.getQuantity());
    }
    @Test
    void insufficientMoneyDoesNotDispense() {
        Snack coke = new Snack("Coke", 1.50, 1);
        SnackDispenseHandler handler = new SnackDispenseHandler(coke);

        assertFalse(handler.dispenseSnack("Coke", 1.00));
        assertEquals(1, coke.getQuantity());
    }
    @Test
    void handlerCannotDispenseEmptySnack() {
        SnackDispenseHandler handler = new SnackDispenseHandler(new Snack("Snickers",2.00, 0));
        assertFalse(handler.dispenseSnack("Snickers",2.00));
    }
    @Test
    void unknownSnackReturnsFalse() {
        SnackDispenseHandler handler =
                new SnackDispenseHandler(new Snack("Coke", 1.50, 1));

        assertFalse(handler.dispenseSnack("Unknown", 2.00));
    }
}
