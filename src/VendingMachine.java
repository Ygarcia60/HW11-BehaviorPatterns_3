import java.util.ArrayList;
import java.util.List;


public class VendingMachine  {
    private final List<Snack> snacks;
    private final SnackDispenseHandler dispenser;

    private StateOfVendingMachine state;
    private Snack selectedSnack;
    private double money;

    public VendingMachine(List<Snack> snacks) {
        if (snacks.isEmpty()) {
            throw new IllegalArgumentException("Add at least one snack");
        }

        this.snacks = new ArrayList<>(snacks);
        this.state = new IdleState();

        //Build the CHAIN in the order supplied by the caller
        dispenser = new SnackDispenseHandler(this.snacks.get(0));
        SnackDispenseHandler current = dispenser;

        for (int i = 1; i < this.snacks.size(); i++) {
            SnackDispenseHandler next = new SnackDispenseHandler(this.snacks.get(i));

            current.setNext(next);
            current = next;
        }
    }

    //User actions are delegated to the current state
    public void selectSnack(String name) {
        state.selectSnack(this,name);
    }
    public void insertMoney(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be a positive number");
        }
        state.insertMoney(this,amount);
    }

    public void dispenseSnack() {
        state.dispenseSnack(this);
    }
    public StateOfVendingMachine getState() {
        return state;
    }
    public Snack getSelectedSnack() {
        return selectedSnack;
    }
    public double getMoney() {
        return money;
    }
    //helpers used by state classes
    Snack findSnack(String name) {
        for (Snack snack : snacks) {
            if (snack.getName().equalsIgnoreCase(name)) {
                return snack;
            }
        }
        return null;
    }
    void setState(StateOfVendingMachine state) {
        this.state = state;
    }
    void setSelectedSnack(Snack snack) {
        selectedSnack = snack;
    }
    void addMoney(double amount) {
        money += amount;
    }
    boolean dispenseSelectedSnack() {
        return dispenser.dispenseSnack(selectedSnack.getName(), money);
    }
    void reset() {
        selectedSnack = null;
        money = 0;
        state = new IdleState();
    }
}
