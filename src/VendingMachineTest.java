
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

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
    @Test
    void machineStartsIdle() {
        VendingMachine machine =
                new VendingMachine(List.of(new Snack("Coke", 1.50, 1)));

        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    void selectingSnackStartsWaiting() {
        Snack coke = new Snack("Coke", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke));

        machine.selectSnack("Coke");

        assertSame(coke, machine.getSelectedSnack());
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
    }

    @Test
    void insufficientPaymentKeepsMachineWaiting() {
        Snack coke = new Snack("Coke", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke));
        machine.selectSnack("Coke");

        machine.insertMoney(1.00);
        machine.dispenseSnack();

        assertEquals(1.00, machine.getMoney(), 0.001);
        assertEquals(1, coke.getQuantity());
        assertTrue(machine.getState() instanceof WaitingForMoneyState);
    }

    @Test
    void successfulPurchaseReturnsToIdle() {
        Snack coke = new Snack("Coke", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke));
        machine.selectSnack("Coke");

        machine.insertMoney(2.00);
        machine.dispenseSnack();

        assertEquals(0, coke.getQuantity());
        assertEquals(0.00, machine.getMoney(), 0.001);
        assertNull(machine.getSelectedSnack());
        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    void soldOutSnackEndsTransaction() {
        VendingMachine machine =
                new VendingMachine(List.of(new Snack("Snickers", 2.00, 0)));
        machine.selectSnack("Snickers");

        machine.insertMoney(2.00);
        machine.dispenseSnack();

        assertEquals(0.00, machine.getMoney(), 0.001);
        assertTrue(machine.getState() instanceof IdleState);
    }
    @Test
    void idleStateRejectsMoneyAndDispensing() {
        Snack coke = new Snack("Coke", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke));

        machine.insertMoney(1.00);
        machine.dispenseSnack();

        assertEquals(0.00, machine.getMoney(), 0.001);
        assertEquals(1, coke.getQuantity());
        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    void unknownSelectionKeepsMachineIdle() {
        VendingMachine machine =
                new VendingMachine(List.of(new Snack("Coke", 1.50, 1)));

        machine.selectSnack("Unknown");

        assertNull(machine.getSelectedSnack());
        assertTrue(machine.getState() instanceof IdleState);
    }

    @Test
    void waitingStateKeepsOriginalSelection() {
        Snack coke = new Snack("Coke", 1.50, 1);
        Snack pepsi = new Snack("Pepsi", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke, pepsi));
        machine.selectSnack("Coke");

        machine.selectSnack("Pepsi");

        assertSame(coke, machine.getSelectedSnack());
    }

    @Test
    void dispensingStateRejectsSelectionAndMoney() {
        Snack coke = new Snack("Coke", 1.50, 1);
        VendingMachine machine = new VendingMachine(List.of(coke));
        machine.selectSnack("Coke");

        // Enter this brief state directly to test its restrictions.
        machine.setState(new DispensingSnackState());
        machine.selectSnack("Unknown");
        machine.insertMoney(1.00);

        assertSame(coke, machine.getSelectedSnack());
        assertEquals(0.00, machine.getMoney(), 0.001);
    }

    @Test
    void invalidMoneyIsRejected() {
        VendingMachine machine =
                new VendingMachine(List.of(new Snack("Coke", 1.50, 1)));

        assertThrows(IllegalArgumentException.class,
                () -> machine.insertMoney(-1.00));
    }

    @Test
    void driverRunsWithoutErrors() {
        assertDoesNotThrow(
                () -> VendingMachineDriver.main(new String[0]));
    }
}
