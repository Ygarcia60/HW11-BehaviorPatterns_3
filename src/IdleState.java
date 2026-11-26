public class IdleState implements StateOfVendingMachine{

    @Override
    public void selectSnack(VendingMachine machine, String name) {
        Snack snack = machine.findSnack(name);

        if(snack == null) {
            System.out.println("Unknown Snack: " + name);
            return;
        }
        machine.setSelectedSnack(snack);
        machine.setState(new WaitingForMoneyState());

        System.out.printf("Selected %s. Price: $%.2f%n", snack.getName(), snack.getPrice());
    }
    @Override
    public void insertMoney(VendingMachine machine, double amount) {
        System.out.printf(
                "Select a snack first. Returned: $%.2f%n", amount);
    }

    @Override
    public void dispenseSnack(VendingMachine machine) {
        System.out.println("Select a snack first.");
    }
}
