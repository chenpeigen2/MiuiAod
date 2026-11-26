package android.provider;

import android.content.ContentResolver;

public class MiuiSettings {
    public static class System {
        public static boolean getBoolean(ContentResolver resolver, String key, boolean def) {
            return def;
        }
        public static String getString(ContentResolver resolver, String key) {
            return null;
        }
        public static boolean putBoolean(ContentResolver resolver, String key, boolean value) {
            return false;
        }
    }
    public static class Global {
        public static boolean getBoolean(ContentResolver resolver, String key, boolean def) {
            return def;
        }
        public static boolean getBoolean(ContentResolver resolver, String key) {
            return false;
        }
    }
}
