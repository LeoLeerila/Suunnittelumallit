package A16;

public class SmartRemote extends AdvancedRemote{

    public SmartRemote(Device device) {
        super(device);
    }

    public void voiceControl() {
        System.out.println("Remote: voice control");
    }

    public void browseInternet() {
        System.out.println("Remote: browse internet");
        try {
            ((SmartTv) device).browseInternet();
        } catch (ClassCastException e) {
            System.out.println("Remote: Device does not support internet browsing");
        }
        
    }
    
}
