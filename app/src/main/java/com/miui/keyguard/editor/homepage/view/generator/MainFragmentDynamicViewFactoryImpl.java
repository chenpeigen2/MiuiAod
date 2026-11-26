package com.miui.keyguard.editor.homepage.view.generator;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.homepage.view.CrossViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainFragmentDynamicViewFactoryImpl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MainFragmentDynamicViewFactoryImpl extends DynamicViewFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragmentDynamicViewFactoryImpl(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.miui.keyguard.editor.homepage.view.generator.DynamicViewFactory
    public View create(FactoryParams factoryParams) {
        FrameLayout generateRootLayout = generateRootLayout();
        CrossViewPager generateCrossViewPager = generateCrossViewPager();
        generateRootLayout.addView(generateCrossViewPager);
        generateCrossViewPager.performFinishInflated();
        generateRootLayout.addView(generateScreenshotContainer());
        return generateRootLayout;
    }

    private final FrameLayout generateRootLayout() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(generateFrameLayoutParams(matchParent(), matchParent()));
        return frameLayout;
    }

    public final CrossViewPager generateCrossViewPager() {
        CrossViewPager crossViewPager = new CrossViewPager(getContext(), null);
        crossViewPager.setId(R.id.kg_viewpager_cross);
        crossViewPager.setLayoutParams(generateFrameLayoutParams(matchParent(), matchParent()));
        crossViewPager.setBackgroundColor(getColor(R.color.kg_editor_background));
        return crossViewPager;
    }

    public final FrameLayout generateScreenshotContainer() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(R.id.kg_screenshot_container);
        FrameLayout.LayoutParams generateFrameLayoutParams = generateFrameLayoutParams(wrapContent(), wrapContent());
        generateFrameLayoutParams.gravity = 8388661;
        frameLayout.setLayoutParams(generateFrameLayoutParams);
        frameLayout.setVisibility(8);
        return frameLayout;
    }
}
