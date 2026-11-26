package com.miui.keyguard.editor.settings;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.miui.keyguard.editor.R;
import com.miui.keyguard.editor.settings.util.ViewUtilKt;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SettingsTemplateApplyingLayer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SettingsTemplateApplyingLayer extends AbstractSettingsFakeTemplateLayer {
    public static final Companion Companion = new Companion(null);
    public ImageView deleteButton;
    public ConstraintLayout leftContainer;
    public View leftItemView;
    public ConstraintLayout rightContainer;
    public View rightItemView;
    public ConstraintLayout targetContainer;
    public View targetItemView;
    public final int version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SettingsTemplateApplyingLayer(@NotNull Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SettingsTemplateApplyingLayer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SettingsTemplateApplyingLayer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.version = DeviceUtil.INSTANCE.getEditorVersion(context);
        LayoutInflater.from(context).inflate(R.layout.kg_settings_template_appyling_layer, this);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.parent_container);
        frameLayout.getLayoutParams().width = getContainerWidth();
        frameLayout.getLayoutParams().height = getContainerHeight();
        this.targetContainer = (ConstraintLayout) findViewById(R.id.target_container);
        this.leftContainer = (ConstraintLayout) findViewById(R.id.left_container);
        this.rightContainer = (ConstraintLayout) findViewById(R.id.right_container);
    }

    @Override // com.miui.keyguard.editor.settings.AbstractSettingsFakeTemplateLayer
    public void initLayout(int i, ViewPager2 viewPager2, boolean z) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        super.initLayout(i, viewPager2, z);
        Log.i("Keyguard-Editor-SettingsTemplateApplyingLayer", "applying currentPosition=" + i);
        ISettingsViewHolder findViewHolder = findViewHolder(getRecyclerView(), i);
        if (findViewHolder == null) {
            Log.e("Keyguard-Editor-SettingsTemplateApplyingLayer", "initLayout targetViewHolder == null");
            return;
        }
        ISettingsViewHolder findViewHolder2 = findViewHolder(getRecyclerView(), i - 1);
        this.leftItemView = findViewHolder2 != null ? findViewHolder2.getSelfItemView() : null;
        ISettingsViewHolder findViewHolder3 = findViewHolder(getRecyclerView(), i + 1);
        this.rightItemView = findViewHolder3 != null ? findViewHolder3.getSelfItemView() : null;
        View selfItemView = findViewHolder.getSelfItemView();
        this.targetItemView = selfItemView;
        if (selfItemView != null) {
            setTargetContainerLayout(this.targetContainer, selfItemView);
            fillContent(this.targetContainer, findViewHolder);
            if (findViewHolder instanceof TemplateHistoryViewHolder) {
                ImageView imageView = (ImageView) this.targetContainer.findViewById(R.id.template_delete_button);
                imageView.setVisibility(this.version >= 49 ? 0 : 8);
                this.deleteButton = imageView;
            }
        }
        View view = this.rightItemView;
        if (view != null) {
            setNeighboringContainerLayout(this.rightContainer, view);
            fillContent(this.rightContainer, findViewHolder3);
        }
        View view2 = this.leftItemView;
        if (view2 != null) {
            setNeighboringContainerLayout(this.leftContainer, view2);
            fillContent(this.leftContainer, findViewHolder2);
        }
    }

    public final void hideLoadingByAnim(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.version >= 49) {
            ImageView imageView = this.deleteButton;
            if (imageView == null) {
                callback.invoke();
                return;
            } else {
                if (imageView != null) {
                    ViewUtilKt.hideByAlphaAnim(imageView, callback);
                    return;
                }
                return;
            }
        }
        callback.invoke();
    }

    /* compiled from: SettingsTemplateApplyingLayer.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
