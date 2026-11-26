import java.util.List;
public class VendingMachineDriver {
    public static void main(String[] args) {
        Snack coke = new Snack("Coke", 1.50,2);
        Snack pepsi = new Snack("Pepsi",1.50,2);
        Snack cheetos = new Snack("Cheetos", 1.75, 2);
        Snack doritos = new Snack("Doritos", 1.75, 2);
        Snack kitKat = new Snack("KitKat", 2.00, 2);
        Snack snickers = new Snack("Snickers", 2.00, 1);

        //list order determines the handler chain order
        VendingMachine machine = new VendingMachine(List.of(coke,pepsi,cheetos,doritos,kitKat,snickers));

        System.out.println("=== Purchase Coke with exact payment ===");
        machine.selectSnack("Coke");
        machine.insertMoney(1.50);
        machine.dispenseSnack();

        System.out.println("\n=== Purchase Pepsi and receive change ===");
        machine.selectSnack("Pepsi");
        machine.insertMoney(2.00);
        machine.dispenseSnack();

        System.out.println("\n=== Add more money for Cheetos ===");
        machine.selectSnack("Cheetos");
        machine.insertMoney(1.00);
        machine.dispenseSnack(); // Insufficient payment.

        machine.insertMoney(0.75);
        machine.dispenseSnack();

        System.out.println("\n=== Purchase Doritos ===");
        machine.selectSnack("Doritos");
        machine.insertMoney(1.75);
        machine.dispenseSnack();

        System.out.println("\n=== Purchase KitKat ===");
        machine.selectSnack("KitKat");
        machine.insertMoney(2.00);
        machine.dispenseSnack();

        System.out.println("\n=== Purchase the last Snickers ===");
        machine.selectSnack("Snickers");
        machine.insertMoney(2.00);
        machine.dispenseSnack();

        System.out.println("Snickers remaining: " + snickers.getQuantity());

        System.out.println("\n=== Attempt to purchase sold-out Snickers ===");
        machine.selectSnack("Snickers");
        machine.insertMoney(2.00);
        machine.dispenseSnack();

        System.out.println("\n=== Final inventory ===");
        for (Snack snack :
                List.of(coke, pepsi, cheetos, doritos, kitKat, snickers)) {
            System.out.println(
                    snack.getName() + ": " + snack.getQuantity());
        }
    }
}
