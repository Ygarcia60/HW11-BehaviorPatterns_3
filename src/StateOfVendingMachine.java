public interface StateOfVendingMachine {
    void selectSnack(VendingMachine machine, String name);

    void insertMoney(VendingMachine machine, double amount);

    void dispenseSnack(VendingMachine machine);
}
