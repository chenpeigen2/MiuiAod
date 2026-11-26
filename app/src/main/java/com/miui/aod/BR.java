package com.miui.aod;

/**
 * Empty BR stub.
 *
 * <p>The original APK ships {@code com.miui.aod.BR} as an empty class (the app has no
 * {@code <layout>} resources, so AGP's databinding generator emitted no BR fields).
 * {@code androidx/databinding/DataBinderMapperImpl} in {@code libs/classes.jar} still
 * hard-references the sibling {@code DataBinderMapperImpl}, which in turn references this
 * class, so it must exist at runtime.
 */
public final class BR {
    private BR() {
    }
}
