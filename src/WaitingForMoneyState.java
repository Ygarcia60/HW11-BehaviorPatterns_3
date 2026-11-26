public class WaitingForMoneyState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine machine, String name) {
        System.out.println("Finish the current purchase first.");
    }

    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        machine.addMoney(amount);

        System.out.printf(
                "Total inserted: $%.2f%n", machine.getMoney());
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        if (machine.getMoney() < machine.getSelectedSnack().getPrice()) {
            System.out.println("Please insert more money.");
            return;
        }

        machine.setState(new DispensingSnackState());
        machine.dispenseSnack();
    }
}
