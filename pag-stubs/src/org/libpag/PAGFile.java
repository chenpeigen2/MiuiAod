package org.libpag;

import android.content.res.AssetManager;

/** Compile-time stand-in; see PAGImageView for rationale. */
public class PAGFile extends PAGComposition {
    public PAGFile(long nativeObject) { super(nativeObject); }

    public static PAGFile Load(AssetManager manager, String path) { return null; }
    public static PAGFile Load(byte[] bytes) { return null; }

    public double getProgress() { return 0.0d; }
    public PAGText getTextData(int index) { return null; }
    public int numImages() { return 0; }
    public int numTexts() { return 0; }
    public String path() { return null; }
    public void removeAllLayers() {}
    public void replaceImage(int index, PAGImage image) {}
    public void replaceText(int index, PAGText text) {}

    public interface LoadListener {
        void onLoad(PAGFile pagFile);
    }
}
