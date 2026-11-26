package miui.os;

/**
 * Stub for the platform-private {@code miui.os.UserHandle}.
 *
 * <p>The AOD app reads the per-user wallpaper directory through this MIUI
 * extension of {@code android.os.UserHandle}; the class is provided by the
 * device framework at runtime.  Compile-time stub only.
 */
public class UserHandle {
    public static int myUserId() {
        return 0;
    }

    public static int getUserId() {
        return 0;
    }
}
