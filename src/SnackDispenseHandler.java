public class SnackDispenseHandler {
    private final Snack snack;
    private SnackDispenseHandler next;

    public SnackDispenseHandler(Snack snack) {
        this.snack = snack;
    }

    public void setNext(SnackDispenseHandler next) {
        this.next = next;
    }

    public boolean dispenseSnack(String snackName, double money) {
        if (snack.getName().equalsIgnoreCase(snackName)) {
            //this handler OWNS the selected snack
            if (money < snack.getPrice()) {
                return false;
            }
            return snack.takeOne();
        }

        // a different handler may own the selected snack
        if (next != null) {
            return next.dispenseSnack(snackName, money);
        }
        return false;
    }
}
