package com.miui.aod.icu;

import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import androidx.core.util.Consumer;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.aod.icu.GetZoneNameTask;
import com.miui.aod.settings.AodStyleSelectActivity;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import miui.os.Build;

/* compiled from: ICUManager.kt */
@Metadata
/* loaded from: classes.dex */
public final class ICUManager {
    public static final ICUManager INSTANCE = new ICUManager();

    public final int getThickInJapan() {
        return 400;
    }

    public final int getWeightInJapan() {
        return TextStyleCategoryInfo.MAX_FONT_WEIGHT;
    }

    public final boolean isBoldInJapan(int i) {
        return i >= 700;
    }

    public final boolean isJapanBuild() {
        String region = Build.getRegion();
        Intrinsics.checkNotNullExpressionValue(region, "getRegion(...)");
        return StringsKt.startsWith(region, "JP", false);
    }

    public final void loadCity(final TextView textView, Context context, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        loadCity(context, timeZone, new Consumer() { // from class: com.miui.aod.icu.ICUManager$$ExternalSyntheticLambda0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                ICUManager.loadCity$lambda$0(textView, (String) obj);
            }
        });
    }

    public static final void loadCity$lambda$0(TextView textView, String str) {
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public final void loadCity(Context context, TimeZone timeZone, final Consumer consumer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        final boolean areEqual = Intrinsics.areEqual(context.getClass(), AodStyleSelectActivity.class);
        Log.v("ICUManager", String.valueOf(areEqual));
        if (timeZone != null) {
            if (Intrinsics.areEqual(timeZone.getID(), TimeZone.getDefault().getID())) {
                if (areEqual) {
                    ConcurrentHashMap zoneMap = AodStyleSelectActivity.getZoneMap();
                    if (zoneMap != null) {
                        if (zoneMap.containsKey("content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info")) {
                            String str = (String) zoneMap.get("content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info");
                            Log.v("ICUManager", "useCache");
                            consumer.accept(str);
                            return;
                        }
                    } else {
                        Log.v("ICUManager", "mZoneMap init");
                        AodStyleSelectActivity.initZoneMap();
                    }
                }
                GetZoneNameTask.doTask(new GetZoneNameTask.OnGetZoneNameCompleteListener() { // from class: com.miui.aod.icu.ICUManager$loadCity$2$3
                    @Override // com.miui.aod.icu.GetZoneNameTask.OnGetZoneNameCompleteListener
                    public void onComplete(String str2) {
                        if (areEqual && str2 != null) {
                            ConcurrentHashMap zoneMap2 = AodStyleSelectActivity.getZoneMap();
                            if (zoneMap2 != null) {
                            }
                            Log.v("ICUManager", "put value");
                        }
                        consumer.accept(str2);
                    }
                }, context, "content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info");
                return;
            }
            if (areEqual) {
                ConcurrentHashMap zoneMap2 = AodStyleSelectActivity.getZoneMap();
                if (zoneMap2 != null) {
                    if (zoneMap2.containsKey("content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info")) {
                        String str2 = (String) zoneMap2.get("content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info");
                        Log.v("ICUManager", "useCache 2");
                        consumer.accept(str2);
                        return;
                    }
                } else {
                    Log.v("ICUManager", "mZoneMap init city2");
                    AodStyleSelectActivity.initZoneMap();
                }
            }
            GetZoneNameTask.doTask(new GetZoneNameTask.OnGetZoneNameCompleteListener() { // from class: com.miui.aod.icu.ICUManager$loadCity$2$6
                @Override // com.miui.aod.icu.GetZoneNameTask.OnGetZoneNameCompleteListener
                public void onComplete(String str3) {
                    if (areEqual && str3 != null) {
                        ConcurrentHashMap zoneMap3 = AodStyleSelectActivity.getZoneMap();
                        if (zoneMap3 != null) {
                        }
                        Log.v("ICUManager", "put value 2");
                    }
                    consumer.accept(str3);
                }
            }, context, "content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info");
        }
    }

    public final boolean smartOnlySupportOuterDevice() {
        return Build.DEVICE.equals("babylon");
    }

    public final boolean smartOnlySupportInnerDevice() {
        return Build.DEVICE.equals("ruyi");
    }
}
