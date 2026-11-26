package org.libpag;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;

/**
 * Compile-time stand-in for the PAG (Portable Animated Graphics) Android SDK.
 *
 * The original APK does not embed `org.libpag` either: it is a runtime
 * dependency supplied by the platform / by the app that hosts the AOD plugin.
 * `classes.jar` therefore only carries *references* to it, and javac needs the
 * types present to compile `PagViewBase` and the MAML PAG elements.
 *
 * This stub reproduces exactly the members `classes.jar` links against.  It is
 * never packaged into the APK: `app/build.gradle.kts` puts it on
 * `compileOnly`, so the real PAG SDK still satisfies the references at runtime.
 */
public class PAGImageView extends ImageView {
    public android.graphics.Bitmap currentImage() { return null; }
    public PAGImageView(Context context) { super(context); }
    public PAGImageView(Context context, AttributeSet attrs) { super(context, attrs); }
    public PAGImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public boolean flush() { return false; }

    @Override
    protected void onDraw(Canvas canvas) { super.onDraw(canvas); }

    public interface PAGImageViewListener {
        void onAnimationUpdate(PAGImageView view);
    }
}
