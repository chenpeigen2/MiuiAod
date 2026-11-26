package com.miui.aod;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;

import androidx.databinding.DataBindingComponent;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.ViewDataBinding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Reconstructed databinding mapper stub.
 *
 * <p>The app declares no {@code <layout>} resources, so AGP's databinding processor would
 * emit an empty mapper. This class reproduces the exact shape the original APK shipped (see
 * {@code decompile/apktool_full/smali/com/miui/aod/DataBinderMapperImpl.smali}) because
 * {@code androidx/databinding/DataBinderMapperImpl} inside {@code libs/classes.jar} hard-codes
 * {@code new com.miui.aod.DataBinderMapperImpl()} in its constructor, and
 * {@code androidx.databinding.DataBindingUtil}'s static initializer instantiates that class.
 * Without it, any {@code DataBindingUtil} use throws {@link NoClassDefFoundError}.
 */
public class DataBinderMapperImpl extends DataBinderMapper {

    /** Always empty: no databinding layouts exist in this app. */
    public static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    public DataBinderMapperImpl() {
        super();
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
        int localLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
        if (localLayoutId > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
        if (views == null || views.length == 0) {
            return null;
        }
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId) > 0 && views[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override
    public int getLayoutId(String tag) {
        if (tag == null) {
            return 0;
        }
        Integer value = InnerLayoutIdLookup.sKeys.get(tag);
        return value == null ? 0 : value;
    }

    @Override
    public String convertBrIdToString(int localId) {
        return InnerBrLookup.sKeys.get(localId);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList<DataBinderMapper> result = new ArrayList<>(2);
        result.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        result.add(new com.miui.keyguard.editor.DataBinderMapperImpl());
        return result;
    }

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys = new SparseArray<>(3);

        static {
            sKeys.put(0, "_all");
            sKeys.put(1, "dataBean");
            sKeys.put(2, "vm");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }
    }
}
