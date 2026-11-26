package com.android.internal.annotations;

/**
 * Compile-time stub for the AOSP hidden annotation referenced by android.jar class files.
 * Runtime retention is not needed: it only appears as a RuntimeInvisibleAnnotations entry.
 */
public @interface VisibleForTesting {
    enum Visibility {
        PACKAGE,
        PROTECTED,
        PRIVATE
    }

    Visibility visibility() default Visibility.PRIVATE;
}
