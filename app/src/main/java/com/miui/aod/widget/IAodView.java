package com.miui.aod.widget;

import android.widget.ImageView;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IAodView.kt */
@Metadata
/* loaded from: classes.dex */
public interface IAodView {
    void bindNotificationIconView(ImageView imageView, int i);

    List getNotificationDatas();
}
