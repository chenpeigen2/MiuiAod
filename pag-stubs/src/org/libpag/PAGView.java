package org.libpag;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/** Compile-time stand-in; see PAGImageView for rationale. */
public class PAGView extends PAGImageView {
    public PAGView(Context context) { super(context); }

    public void addListener(PAGViewListener listener) {}
    public void freeCache() {}
    public double getProgress() { return 0.0d; }
    public void pause() {}
    public void play() {}
    @Override
    public void setBackground(Drawable background) { super.setBackground(background); }
    public void setComposition(PAGComposition composition) {}
    @Override
    public void setLayoutParams(ViewGroup.LayoutParams params) { super.setLayoutParams(params); }
    public void setPathAsync(String path, PAGFile.LoadListener listener) {}
    public void setProgress(double value) {}
    public void setRepeatCount(int value) {}
    public void setScaleMode(int value) {}
    public void stop() {}

    public interface PAGViewListener {
        void onAnimationEnd(PAGView view);
        void onAnimationStart(PAGView view);
        void onAnimationUpdate(PAGView view);
    }
}
