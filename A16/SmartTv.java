package A16;

public class SmartTv extends Tv {
    private boolean browsingInternet = false;
    public void browseInternet() {
        browsingInternet = !browsingInternet;
    }

    @Override
    public void printStatus() {
        System.out.println("------------------------------------");
        System.out.println("| I'm TV set.");
        System.out.println("| I'm " + (super.isEnabled() ? "enabled" : "disabled"));
        System.out.println("| Current volume is " + super.getVolume() + "%");
        System.out.println((browsingInternet ? ("| Browsing internet") : ("| Current channel is " + super.getChannel())));
        System.out.println("------------------------------------\n");
    }
}
