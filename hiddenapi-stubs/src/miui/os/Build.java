package miui.os;

public class Build {
    public static final boolean IS_INTERNATIONAL_BUILD =
            Boolean.getBoolean("miui.build.international");
    public static final String DEVICE = System.getProperty("miui.build.device", "");
    public static final String HARDWARE = System.getProperty("miui.build.hardware", "");
    public static final String TYPE = System.getProperty("miui.build.type", "");
    // The real APK reads `miuix.os.Build.IS_TABLET`; jadx mis-resolved the
    // package to `miui.os.Build`.  Both stubs are compile-only, so exposing
    // the field here keeps the decompiled sources buildable without changing
    // the APK (the stubs never enter the dex).
    public static final boolean IS_TABLET = false;

    public static String getRegion() {
        return System.getProperty("miui.build.region", "CN");
    }
}
