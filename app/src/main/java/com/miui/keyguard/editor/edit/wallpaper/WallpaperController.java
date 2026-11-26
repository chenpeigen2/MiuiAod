package com.miui.keyguard.editor.edit.wallpaper;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.EditorApplicationProxy;
import com.miui.keyguard.editor.data.bean.SensorWallpaperPrams;
import com.miui.keyguard.editor.data.bean.WallpaperWhich;
import com.miui.keyguard.editor.data.template.TemplateApi;
import com.miui.keyguard.editor.data.template.WallpaperApplyParam;
import com.miui.keyguard.editor.utils.BaseWallpaperController;
import com.miui.keyguard.editor.utils.DeviceType;
import com.miui.keyguard.editor.utils.DeviceUtil;
import com.miui.keyguard.editor.utils.PickWallpaperColorInfo;
import com.miui.miwallpaper.MiuiWallpaperManager;
import com.miui.miwallpaper.material.MiuiColorScheme;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WallpaperController.kt */
@Metadata
@WorkerThread
/* loaded from: classes2.dex */
public final class WallpaperController extends BaseWallpaperController implements IWallpaperController {
    public static final Companion Companion = new Companion(null);
    public static volatile WallpaperController instance;
    public Set _supportPreviewEffectList;
    public boolean isThirdLockscreenWallpaper;
    public boolean isWallpaperSupportWaitImage;

    /* compiled from: WallpaperController.kt */
    @Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[DeviceType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceType.PAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceType.FOLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ WallpaperController(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public WallpaperController(Context context) {
        super(context);
    }

    public final boolean isWallpaperSupportWaitImage() {
        return this.isWallpaperSupportWaitImage;
    }

    /* compiled from: WallpaperController.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final WallpaperController getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return getInstance(context, true);
        }

        public final WallpaperController getInstance(Context context, boolean z) {
            WallpaperController wallpaperController;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!z || !Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                WallpaperController wallpaperController2 = WallpaperController.instance;
                if (wallpaperController2 != null) {
                    return wallpaperController2;
                }
                synchronized (this) {
                    wallpaperController = WallpaperController.instance;
                    if (wallpaperController == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        wallpaperController = new WallpaperController(applicationContext, null);
                        WallpaperController.instance = wallpaperController;
                        wallpaperController.refreshMiuiWallpaperInfo(context);
                    }
                }
                return wallpaperController;
            }
            throw new RuntimeException("getInstance must be call in work thread!");
        }

        public final WallpaperController getInstance() {
            return WallpaperController.instance;
        }

        public final WallpaperWhich getCurrentWallpaperWhich(Context context) {
            if (context == null) {
                context = EditorApplicationProxy.Companion.getApplication();
            }
            if (DeviceUtil.INSTANCE.isFoldSmallScreen(context)) {
                return WallpaperWhich.SmallLock.INSTANCE;
            }
            return WallpaperWhich.LockWhich.INSTANCE;
        }

        public final PickWallpaperColorInfo getPickWallpaperColorInfo(String str, Integer num, Integer num2) {
            HashSet apply_with_clock_style_template;
            PickWallpaperColorInfo pickWallpaperColorInfo = new PickWallpaperColorInfo(str == null ? "classic" : str, null, null);
            apply_with_clock_style_template = WallpaperControllerKt.getAPPLY_WITH_CLOCK_STYLE_TEMPLATE();
            if (CollectionsKt.contains(apply_with_clock_style_template, str)) {
                pickWallpaperColorInfo.setClockInfoStyle(num);
                pickWallpaperColorInfo.setSignatureAlignment(num2);
                return pickWallpaperColorInfo;
            }
            pickWallpaperColorInfo.setClockInfoStyle(null);
            pickWallpaperColorInfo.setSignatureAlignment(null);
            return pickWallpaperColorInfo;
        }

        public final boolean isWallpaperSupportWaitImage(Context context) {
            Object m1054constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.miui.miwallpaper", 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                Bundle bundle = applicationInfo.metaData;
                boolean z = false;
                Integer valueOf = bundle != null ? Integer.valueOf(bundle.getInt("com_miui_miwallpaper_imageDrawEndCallback", 0)) : null;
                if (valueOf != null && valueOf.intValue() > 0) {
                    z = true;
                }
                m1054constructorimpl = (Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m1054constructorimpl = (ResultKt.createFailure(th));
            }
            Throwable m1056exceptionOrNullimpl = ((m1054constructorimpl) instanceof kotlin.Result.Failure ? ((kotlin.Result.Failure) (m1054constructorimpl)).exception : null);
            if (m1056exceptionOrNullimpl != null) {
                Log.d("WallpaperController", "read miwallpaper error:" + m1056exceptionOrNullimpl);
                m1054constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) m1054constructorimpl).booleanValue();
        }
    }

    public final void refreshMiuiWallpaperInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isWallpaperSupportWaitImage = Companion.isWallpaperSupportWaitImage(context);
        boolean z = !TemplateApi.Companion.getInstance(context).isMiuiSetLockWallpaper();
        this.isThirdLockscreenWallpaper = z;
        Log.w("WallpaperController", "refreshMiuiWallpaperInfo: isWallpaperSupportWaitImage=" + this.isWallpaperSupportWaitImage + " isThirdLockscreenWallpaper=" + z);
    }

    public final boolean needResetMagicType() {
        Log.d("WallpaperController", "needResetMagicType: isWallpaperSupportWaitImage=" + this.isWallpaperSupportWaitImage + " isThirdLockscreenWallpaper=" + this.isThirdLockscreenWallpaper);
        return this.isWallpaperSupportWaitImage && this.isThirdLockscreenWallpaper;
    }

    public Bitmap getLockWallpaperPreview(Context context) {
        WallpaperWhich wallpaperWhich;
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isFold() && !deviceUtil.isFoldLargeScreen(context)) {
            wallpaperWhich = WallpaperWhich.SmallLock.INSTANCE;
        } else {
            wallpaperWhich = WallpaperWhich.LockWhich.INSTANCE;
        }
        return getWallpaperPreview(wallpaperWhich);
    }

    public Bitmap getHomeWallpaperPreview(Context context) {
        WallpaperWhich wallpaperWhich;
        Intrinsics.checkNotNullParameter(context, "context");
        DeviceUtil deviceUtil = DeviceUtil.INSTANCE;
        if (deviceUtil.isFold() && !deviceUtil.isFoldLargeScreen(context)) {
            wallpaperWhich = WallpaperWhich.SmallHome.INSTANCE;
        } else {
            wallpaperWhich = WallpaperWhich.HomeWhich.INSTANCE;
        }
        return getWallpaperPreview(wallpaperWhich);
    }

    public void applyImageLockWallpaper(Bitmap wallpaper, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Pair originWallpaperWH, WallpaperApplyParam param, boolean z6) {
        WallpaperWhich homeWhich;
        Intrinsics.checkNotNullParameter(wallpaper, "wallpaper");
        Intrinsics.checkNotNullParameter(originWallpaperWH, "originWallpaperWH");
        Intrinsics.checkNotNullParameter(param, "param");
        if (z6) {
            homeWhich = getAllWhich();
        } else if (z) {
            homeWhich = getLockWhich();
        } else {
            homeWhich = getHomeWhich();
        }
        Log.d("WallpaperController", "applyImageLockWallpaper: lite device which=" + homeWhich + " isLock=" + z + ",enableBlur = " + z4 + ", homeEnableBlur = " + param.getHomeEnableBlur() + " applyAll=" + z6);
        applyImageWallpaper(wallpaper, i, homeWhich, z2, z3, z4, z5, i2, originWallpaperWH, param);
        Log.d("WallpaperController", "applyImageLockWallpaper: end");
    }

    public final List getVideoDepthBitmap() {
        return getMiuiWallpaperManager().getVideoDepthScreenshot();
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.IWallpaperController
    public void applyVideoWallpaper(String str, Object obj, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Boolean bool) {
        WallpaperWhich homeWhich;
        if (z5) {
            homeWhich = getAllWhich();
        } else if (z2) {
            homeWhich = getLockWhich();
        } else {
            homeWhich = getHomeWhich();
        }
        WallpaperWhich wallpaperWhich = homeWhich;
        Log.d("WallpaperController", "applyVideoWallpaper: which=" + wallpaperWhich + " videoPath=" + str + " applyAll=" + z5);
        applyVideoWallpaper(str, obj, z, i, wallpaperWhich, z3, z4, i2, bool);
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.IWallpaperController
    public String getVideoWallpaperOriginPath(WallpaperWhich which) {
        Intrinsics.checkNotNullParameter(which, "which");
        return getVideoWallpaperOriginPathImpl(which);
    }

    public final String getHomeVideoWallpaperOriginPath() {
        return getVideoWallpaperOriginPathImpl(WallpaperWhich.HomeWhich.INSTANCE);
    }

    public final String getDefaultVideoDepthSubject(WallpaperWhich which) {
        Intrinsics.checkNotNullParameter(which, "which");
        return getDefaultVideoDepthSubjectImpl(which);
    }

    public Map getDynamicColor(Context context, Bitmap bitmap, String str, String str2, int i, int i2, Rect rect, WallpaperWhich which) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(which, "which");
        Log.i("WallpaperController", "getDynamicColor: w=" + bitmap.getWidth() + " h=" + bitmap.getHeight() + " lockscreenInfo=" + str + ", rectWhich=" + str2 + ", clockStyle=" + i + ", signatureAlign=" + i2 + "，which=" + which.getWhich());
        return MiuiColorScheme.getMiuiWallpaperPalette(context, bitmap, str, i, i2, str2, rect, which.getWhich());
    }

    @Override // com.miui.keyguard.editor.edit.wallpaper.IWallpaperController
    public void applySuperWallpaper(String str, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        setSuperWallpaper(context, str, z);
    }

    public String getLockWallpaperType() {
        return getMiuiWallpaperType(WallpaperWhich.LockWhich.INSTANCE);
    }

    public String getHomeWallpaperType() {
        return getMiuiWallpaperType(WallpaperWhich.HomeWhich.INSTANCE);
    }

    public String getWallpaperType(DeviceType deviceType, boolean z) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        int i = WhenMappings.$EnumSwitchMapping$0[deviceType.ordinal()];
        if (i == 1) {
            return getMiuiWallpaperType(z ? WallpaperWhich.LockWhich.INSTANCE : WallpaperWhich.HomeWhich.INSTANCE);
        }
        if (i == 2) {
            return getMiuiWallpaperType(z ? WallpaperWhich.LockWhich.INSTANCE : WallpaperWhich.HomeWhich.INSTANCE);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        WallpaperWhich wallpaperWhich = z ? WallpaperWhich.SmallLock.INSTANCE : WallpaperWhich.SmallHome.INSTANCE;
        WallpaperWhich wallpaperWhich2 = z ? WallpaperWhich.LockWhich.INSTANCE : WallpaperWhich.HomeWhich.INSTANCE;
        String miuiWallpaperType = getMiuiWallpaperType(wallpaperWhich);
        return miuiWallpaperType == null ? getMiuiWallpaperType(wallpaperWhich2) : miuiWallpaperType;
    }

    public Boolean isDarkWallpaper(Context context, Bitmap bitmap, String str, String str2, int i, int i2, WallpaperWhich which) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(which, "which");
        Log.i("WallpaperController", "isDarkWallpaper: lockscreenInfo=" + str + ", rectWhich=" + str2 + ", clockStyle=" + i + ", signatureAlign=" + i2 + "， which=" + which.getWhich());
        return Boolean.valueOf(MiuiColorScheme.getIsDeepWallpaper(context, bitmap, str, i, i2, str2, which.getWhich()));
    }

    public void setMiuiSensorWallpaper(Context context, String str, Bitmap bitmap, Bitmap bitmap2, Integer num, Integer num2, Integer num3, Integer num4, Float f, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int which;
        Intrinsics.checkNotNullParameter(context, "context");
        if (DeviceUtil.INSTANCE.isFlip()) {
            which = z3 ? 3 : z4 ? 2 : 1;
        } else if (z3) {
            which = getAllWhich().getWhich();
        } else if (z4) {
            which = getLockWhich().getWhich();
        } else {
            which = getHomeWhich().getWhich();
        }
        setMiuiSensorWallpaper(context, str, bitmap, bitmap2, which, num, num2, num3, num4, f, str2, i, z, z2);
    }

    public boolean curWallpaperIsSupportDark(int i) {
        return getMiuiWallpaperManager().supportDark(WallpaperWhich.LockWhich.INSTANCE.getWhich());
    }

    public Pair getSensorPrams(Context context, boolean z) {
        int which;
        int which2;
        int which3;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            MiuiWallpaperManager miuiWallpaperManager = getMiuiWallpaperManager();
            if (z) {
                which = WallpaperWhich.LockWhich.INSTANCE.getWhich();
            } else {
                which = WallpaperWhich.HomeWhich.INSTANCE.getWhich();
            }
            String miuiWallpaperSensorFilePath = miuiWallpaperManager.getMiuiWallpaperSensorFilePath(which);
            int frameCount = getFrameCount(context, false);
            int frameCount2 = getFrameCount(context, true);
            int stiffness = getStiffness(context);
            int duration = getDuration(context);
            float factor = getFactor(context);
            String animType = getAnimType(context);
            if (isMiuiDefaultWallpaper() && (frameCount <= 0 || frameCount2 < 0 || duration <= 0 || factor <= TextStyleCategoryInfo.MAX_TEXTSIZE || TextUtils.isEmpty(animType))) {
                JSONObject sensorPramsJson = getSensorPramsJson();
                if (sensorPramsJson != null) {
                    Object extractParamsFromJson = extractParamsFromJson(sensorPramsJson, "smallScreenFrameCount");
                    Integer num = extractParamsFromJson instanceof Integer ? (Integer) extractParamsFromJson : null;
                    if (num != null) {
                        frameCount2 = num.intValue();
                    }
                    Object extractParamsFromJson2 = extractParamsFromJson(sensorPramsJson, "stiffness");
                    Integer num2 = extractParamsFromJson2 instanceof Integer ? (Integer) extractParamsFromJson2 : null;
                    if (num2 != null) {
                        stiffness = num2.intValue();
                    }
                    Object extractParamsFromJson3 = extractParamsFromJson(sensorPramsJson, "anim_type");
                    String str = extractParamsFromJson3 instanceof String ? (String) extractParamsFromJson3 : null;
                    if (str != null) {
                        animType = str;
                    }
                    Object extractParamsFromJson4 = extractParamsFromJson(sensorPramsJson, "videoFrameCount");
                    Integer num3 = extractParamsFromJson4 instanceof Integer ? (Integer) extractParamsFromJson4 : null;
                    if (num3 != null) {
                        frameCount = num3.intValue();
                    }
                    Object extractParamsFromJson5 = extractParamsFromJson(sensorPramsJson, "firstAnim");
                    JSONObject jSONObject = extractParamsFromJson5 instanceof JSONObject ? (JSONObject) extractParamsFromJson5 : null;
                    if (jSONObject != null) {
                        factor = jSONObject.getInt("factor");
                        duration = jSONObject.getInt("duration");
                    }
                }
                Log.i("WallpaperController", "getSensorPrams error, getSensorPramsJson: sensorParamsJson=" + sensorPramsJson);
            }
            String str2 = animType;
            Log.i("WallpaperController", "getSensorPrams: allFrame=" + frameCount + ", smallFrames=" + frameCount2 + ", stiffness=" + stiffness + ", duration=" + duration + ", factor=" + factor + ", animType=" + ((Object) str2));
            MiuiWallpaperManager miuiWallpaperManager2 = getMiuiWallpaperManager();
            if (z) {
                which2 = WallpaperWhich.SmallLock.INSTANCE.getWhich();
            } else {
                which2 = WallpaperWhich.SmallHome.INSTANCE.getWhich();
            }
            String miuiWallpaperSensorPreviewFilePath = miuiWallpaperManager2.getMiuiWallpaperSensorPreviewFilePath(which2);
            MiuiWallpaperManager miuiWallpaperManager3 = getMiuiWallpaperManager();
            if (z) {
                which3 = WallpaperWhich.LockWhich.INSTANCE.getWhich();
            } else {
                which3 = WallpaperWhich.HomeWhich.INSTANCE.getWhich();
            }
            return new Pair(miuiWallpaperSensorFilePath, new SensorWallpaperPrams(miuiWallpaperManager3.getMiuiWallpaperSensorPreviewFilePath(which3), miuiWallpaperSensorPreviewFilePath, Integer.valueOf(frameCount), Integer.valueOf(frameCount2), Integer.valueOf(stiffness), Integer.valueOf(duration), Float.valueOf(factor), str2));
        } catch (Exception e) {
            Log.e("WallpaperController", "getSensorPrams: ", e);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @lombok.SneakyThrows
    public final Object extractParamsFromJson(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str)) {
            return null;
        }
        switch (str.hashCode()) {
            case 132460769:
                if (str.equals("firstAnim")) {
                    return jSONObject.getJSONObject(str);
                }
                return null;
            case 320059199:
                if (str.equals("stiffness")) {
                    return Integer.valueOf(jSONObject.getInt(str));
                }
                return null;
            case 612205653:
                if (str.equals("smallScreenFrameCount")) {
                    return Integer.valueOf(jSONObject.getInt(str));
                }
                return null;
            case 934176381:
                if (str.equals("videoFrameCount")) {
                    return Integer.valueOf(jSONObject.getInt(str));
                }
                return null;
            case 1116678312:
                if (str.equals("anim_type")) {
                    return jSONObject.getString(str);
                }
                return null;
            default:
                return null;
        }
    }

    public final JSONObject getSensorPramsJson() {
        try {
            return new JSONObject(FilesKt.readText(new File("/system/media/wallpaper/fold_wallpaper_group/default_sensor_wallpaper_config.json"), null));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean applyFashionGalleryWallpaper(InputStream wallpaperInputStream, int i, boolean z, String str, boolean z2, boolean z3, boolean z4) {
        WallpaperWhich homeWhich;
        Intrinsics.checkNotNullParameter(wallpaperInputStream, "wallpaperInputStream");
        if (z4) {
            homeWhich = getAllWhich();
        } else if (z) {
            homeWhich = getLockWhich();
        } else {
            homeWhich = getHomeWhich();
        }
        Log.i("WallpaperController", "applyFashionGalleryWallpaper: which=" + homeWhich);
        return setFashionGalleryWallpaper(wallpaperInputStream, i, homeWhich.getWhich(), str, z2, z3);
    }

    public String getGalleryJson(int i) {
        return getMiuiWallpaperManager().getGalleryJson(i);
    }

    public Boolean getCurBlurStatus() {
        return Boolean.valueOf(getMiuiWallpaperManager().blurState(WallpaperWhich.LockWhich.INSTANCE.getWhich()));
    }

    public boolean isMiuiWallpaperComponentUsing(int i) {
        return getMiuiWallpaperManager().isMiuiWallpaperComponentUsing(i);
    }

    public int getCurrentMagicType(int i) {
        return getMiuiWallpaperManager().getEffectId(i);
    }

    public Set getCanPreviewEffectList() {
        if (this._supportPreviewEffectList != null && (!this._supportPreviewEffectList.isEmpty())) {
            Set set = this._supportPreviewEffectList;
            Intrinsics.checkNotNull(set);
            return set;
        }
        Stream stream = getMiuiWallpaperManager().getCanPreviewEffectList().stream();
        final Function1 function1 = new Function1() { // from class: com.miui.keyguard.editor.edit.wallpaper.WallpaperController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Integer canPreviewEffectList$lambda$2;
                canPreviewEffectList$lambda$2 = WallpaperController.getCanPreviewEffectList$lambda$2((String) obj);
                return canPreviewEffectList$lambda$2;
            }
        };
        Set set2 = (Set) stream.map(new Function() { // from class: com.miui.keyguard.editor.edit.wallpaper.WallpaperController$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Integer canPreviewEffectList$lambda$3;
                canPreviewEffectList$lambda$3 = WallpaperController.getCanPreviewEffectList$lambda$3(function1, obj);
                return canPreviewEffectList$lambda$3;
            }
        }).collect(Collectors.toSet());
        this._supportPreviewEffectList = set2;
        Log.i("WallpaperController", "getCanPreviewEffectList: " + set2);
        Set set3 = this._supportPreviewEffectList;
        Intrinsics.checkNotNull(set3);
        return set3;
    }

    public static final Integer getCanPreviewEffectList$lambda$3(Function1 function1, Object obj) {
        return (Integer) function1.invoke(obj);
    }

    public static final Integer getCanPreviewEffectList$lambda$2(String str) {
        int i;
        try {
            i = Integer.parseInt(str);
        } catch (Exception e) {
            Log.e("WallpaperController", "getCanPreviewEffectList: ", e);
            i = -1;
        }
        return Integer.valueOf(i);
    }

    public boolean supportReversePlayback(int i) {
        return getMiuiWallpaperManager().supportReversePlayback(i);
    }
}
