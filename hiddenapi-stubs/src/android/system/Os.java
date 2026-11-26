package android.system;

import java.io.FileDescriptor;

/**
 * Stub for the platform-private {@code android.system.Os} helper.
 *
 * <p>The class is provided by the device framework at runtime; this stub only
 * exists so the reconstructed sources compile.  It is never packaged into the
 * APK (the stub jar is {@code compileOnly}).
 */
public final class Os {
    private Os() {
    }

    public static void chmod(String path, int mode) throws ErrnoException {
        throw new UnsupportedOperationException("stub");
    }

    public static void chown(String path, int uid, int gid) throws ErrnoException {
        throw new UnsupportedOperationException("stub");
    }

    public static void close(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException("stub");
    }

    public static FileDescriptor dup(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException("stub");
    }
}
