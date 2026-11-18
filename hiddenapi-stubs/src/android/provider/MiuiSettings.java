package android.provider;

import android.content.ContentResolver;

public class MiuiSettings {
    public static class System {
        public static boolean getBoolean(ContentResolver resolver, String key, boolean def) {
            return def;
        }
    }
}
