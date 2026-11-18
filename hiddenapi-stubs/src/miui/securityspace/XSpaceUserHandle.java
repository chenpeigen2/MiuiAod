package miui.securityspace;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;

public class XSpaceUserHandle {
    public static Drawable getXSpaceIcon(Context context, Drawable drawable, UserHandle userHandle) {
        return drawable;
    }

    public static boolean isXSpaceUser(UserHandle userHandle) {
        return false;
    }
}
