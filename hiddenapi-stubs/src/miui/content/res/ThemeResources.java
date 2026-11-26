package miui.content.res;

/**
 * Stub for the platform-private {@code miui.content.res.ThemeResources}.
 *
 * <p>Provided by the device framework at runtime; compile-time stub only.
 */
public class ThemeResources {
    public static final String THEME_MAGIC_PATH = "/data/system/theme/";

    public static ThemeResources getSystem() {
        throw new UnsupportedOperationException("stub");
    }
    public boolean hasIcon(String name) {
        return false;
    }
    public java.io.InputStream getIconStream(String name, long[] themeData) {
        return null;
    }
    public java.io.InputStream getIconStream(String name) {
        return null;
    }
}
