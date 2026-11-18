package miui.os;

public class Build {
    public static final boolean IS_INTERNATIONAL_BUILD =
            Boolean.getBoolean("miui.build.international");
    public static final String DEVICE = System.getProperty("miui.build.device", "");
    public static final String HARDWARE = System.getProperty("miui.build.hardware", "");
    public static final String TYPE = System.getProperty("miui.build.type", "");

    public static String getRegion() {
        return System.getProperty("miui.build.region", "CN");
    }
}
