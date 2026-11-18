package miui.util;

public class FeatureParser {
    public static boolean hasFeature(String key, int version) {
        return false;
    }

    public static boolean getBoolean(String key, boolean def) {
        return def;
    }

    public static Float getFloat(String key, float def) {
        return Float.valueOf(def);
    }

    public static int getInteger(String key, int def) {
        return def;
    }

    public static int[] getIntArray(String key) {
        return null;
    }
}
