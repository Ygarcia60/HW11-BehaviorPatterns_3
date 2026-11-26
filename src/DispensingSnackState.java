public class DispensingSnackState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine machine, String name) {
        System.out.println("Please wait while dispensing.");
    }
    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.printf("Currently dispensing. Returned: $%.2f%n", amount);
    }
    @Override
    public void dispenseSnack(VendingMachine machine) {
        Snack snack = machine.getSelectedSnack();

        if (machine.dispenseSelectedSnack()) {
            System.out.println("Dispensed: " + snack.getName());

            double change = machine.getMoney() - snack.getPrice();
            System.out.printf("Change returned: $%.2f%n", change);
        }
        else {
            System.out.println("Unable to dispense " + snack.getName());
            System.out.printf("Refund returned: $%.2f%n", machine.getMoney());
        }
        machine.reset();
    }
}
