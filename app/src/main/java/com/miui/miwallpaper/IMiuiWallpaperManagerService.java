package com.miui.miwallpaper;

import android.app.WallpaperColors;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.view.Surface;
import android.view.SurfaceControl;
import android.widget.RemoteViews;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback;
import com.miui.miwallpaper.IMiuiWallpaperManagerCallback;
import com.miui.miwallpaper.IRemoteAnimationFinishedCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IMiuiWallpaperManagerService extends IInterface {

    public static class Default implements IMiuiWallpaperManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback iMiuiKeyguardWallpaperCallback) {
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public boolean blurState(int i) {
            return false;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void changeMiuiWallpaperInfo(int i, Bundle bundle) {
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public int getEffectId(int i) {
            return 0;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public String getGalleryJson(int i) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Map getMiuiLockPartWallpaperIsDeep(int i, boolean z, Map map) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Map getMiuiWallpaperPalette(int i, boolean z, Map map) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public String getMiuiWallpaperPath(String str, int i, boolean z, boolean z2) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public ParcelFileDescriptor getMiuiWallpaperPreview(int i) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public float getMiuiWallpaperSdkVersion() {
            return TextStyleCategoryInfo.MAX_TEXTSIZE;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public int getMiuiWallpaperSdkVersionCode() {
            return 0;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public String getMiuiWallpaperType(int i) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public List getVideoDepthScreenshot() {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Bundle getWallpaperInfo(int i, String str, Bundle bundle) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public boolean isMiuiDefaultWallpaper(int i) {
            return false;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public boolean isMiuiWallpaperComponentUsing(int i) {
            return false;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void registerWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback, int i, String str) {
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void setLockscreenVideoSurface(Surface surface, Surface surface2) {
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void setLockscreenVideoSurfaceVisible(boolean z) {
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Map setWallpaper(int i, String str, String str2, ComponentName componentName, boolean z, List list) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Map setWallpaper2(int i, String str, String str2, ComponentName componentName, boolean z, boolean z2, List list) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public Map setWallpaper3(int i, String str, ComponentName componentName, List list, Bundle bundle) {
            return null;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public boolean supportDark(int i) {
            return false;
        }

        @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
        public void unRegisterWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback) {
        }
    
        @Override
        public void changeDesktopEffectType(Bundle p0, int[] p1) {

        }
        @Override
        public void changeScrollWithScreen(boolean p0) {

        }
        @Override
        public void clearWallpaper(int p0) {

        }
        @Override
        public void clearWallpaperForPackage(int p0, String p1) {

        }
        @Override
        public void controlVideoDepth(int p0) {

        }
        @Override
        public boolean couldSetEffectToDesktop() {
        return false;
        }
        @Override
        public SurfaceControl getBbqSurfaceControl(int p0) {
        return null;
        }
        @Override
        public List getEnablePreviewEffectList(int p0) {
        return null;
        }
        @Override
        public String getLastMiuiWallpaperType(int p0) {
        return null;
        }
        @Override
        public String getMiuiDefaultWallpaperType(int p0) {
        return null;
        }
        @Override
        public String getMiuiPresetWallpaperPath() {
        return null;
        }
        @Override
        public WallpaperColors getMiuiWallpaperColors(int p0) {
        return null;
        }
        @Override
        public ParcelFileDescriptor getMiuiWallpaperRotationPreview(int p0, int p1) {
        return null;
        }
        @Override
        public SurfaceControl getSurfaceControl(int p0) {
        return null;
        }
        @Override
        public int getWallpaperBlurColor(int p0) {
        return 0;
        }
        @Override
        public boolean isCanBeSeeStreaming(boolean p0) {
        return false;
        }
        @Override
        public void resetDesktopStatus() {

        }
        @Override
        public void setGalleryRemoteView(RemoteViews p0, RemoteViews p1) {

        }
        @Override
        public void setLocalVideoSurface(Surface p0) {

        }
        @Override
        public Map setMiuiWallpaper(int p0, String p1, String p2, ComponentName p3, List p4) {
        return null;
        }
        @Override
        public void showWallpaperScreenOnAnim(boolean p0) {

        }
        @Override
        public void showWallpaperUnlockAnim() {

        }
        @Override
        public boolean supportEffectChange(int p0) {
        return false;
        }
        @Override
        public void turnOffFashionGallery(int p0) {

        }
        @Override
        public void updateKeyguardWallpaperRatio(float p0, long p1) {

        }
        @Override
        public void updateKeyguardWallpaperState(boolean p0) {

        }
        @Override
        public void updateKeyguardWallpaperStateAnim(boolean p0, boolean p1, int p2, IRemoteAnimationFinishedCallback p3) {

        }
        @Override
        public void updateKeyguardWallpaperStateAnimBlock(boolean p0, boolean p1, int p2) {

        }
        @Override
        public void updateVideoWallpaperFrame(int p0) {

        }
}

    void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback iMiuiKeyguardWallpaperCallback);

    boolean blurState(int i);

    void changeDesktopEffectType(Bundle bundle, int[] iArr);

    void changeMiuiWallpaperInfo(int i, Bundle bundle);

    void changeScrollWithScreen(boolean z);

    void clearWallpaper(int i);

    void clearWallpaperForPackage(int i, String str);

    void controlVideoDepth(int i);

    boolean couldSetEffectToDesktop();

    SurfaceControl getBbqSurfaceControl(int i);

    int getEffectId(int i);

    List getEnablePreviewEffectList(int i);

    String getGalleryJson(int i);

    String getLastMiuiWallpaperType(int i);

    String getMiuiDefaultWallpaperType(int i);

    Map getMiuiLockPartWallpaperIsDeep(int i, boolean z, Map map);

    String getMiuiPresetWallpaperPath();

    WallpaperColors getMiuiWallpaperColors(int i);

    Map getMiuiWallpaperPalette(int i, boolean z, Map map);

    String getMiuiWallpaperPath(String str, int i, boolean z, boolean z2);

    ParcelFileDescriptor getMiuiWallpaperPreview(int i);

    ParcelFileDescriptor getMiuiWallpaperRotationPreview(int i, int i2);

    float getMiuiWallpaperSdkVersion();

    int getMiuiWallpaperSdkVersionCode();

    String getMiuiWallpaperType(int i);

    SurfaceControl getSurfaceControl(int i);

    List getVideoDepthScreenshot();

    int getWallpaperBlurColor(int i);

    Bundle getWallpaperInfo(int i, String str, Bundle bundle);

    boolean isCanBeSeeStreaming(boolean z);

    boolean isMiuiDefaultWallpaper(int i);

    boolean isMiuiWallpaperComponentUsing(int i);

    void registerWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback, int i, String str);

    void resetDesktopStatus();

    void setGalleryRemoteView(RemoteViews remoteViews, RemoteViews remoteViews2);

    void setLocalVideoSurface(Surface surface);

    void setLockscreenVideoSurface(Surface surface, Surface surface2);

    void setLockscreenVideoSurfaceVisible(boolean z);

    Map setMiuiWallpaper(int i, String str, String str2, ComponentName componentName, List list);

    Map setWallpaper(int i, String str, String str2, ComponentName componentName, boolean z, List list);

    Map setWallpaper2(int i, String str, String str2, ComponentName componentName, boolean z, boolean z2, List list);

    Map setWallpaper3(int i, String str, ComponentName componentName, List list, Bundle bundle);

    void showWallpaperScreenOnAnim(boolean z);

    void showWallpaperUnlockAnim();

    boolean supportDark(int i);

    boolean supportEffectChange(int i);

    void turnOffFashionGallery(int i);

    void unRegisterWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback);

    void updateKeyguardWallpaperRatio(float f, long j);

    void updateKeyguardWallpaperState(boolean z);

    void updateKeyguardWallpaperStateAnim(boolean z, boolean z2, int i, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback);

    void updateKeyguardWallpaperStateAnimBlock(boolean z, boolean z2, int i);

    void updateVideoWallpaperFrame(int i);

    public static abstract class Stub extends Binder implements IMiuiWallpaperManagerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static IMiuiWallpaperManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.miui.miwallpaper.IMiuiWallpaperManagerService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMiuiWallpaperManagerService)) {
                return (IMiuiWallpaperManagerService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            String str;
            ComponentName componentName;
            boolean z;
            boolean z2;
            String str2;
            ComponentName componentName2;
            boolean z3;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.miui.miwallpaper.IMiuiWallpaperManagerService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                return true;
            }
            switch (i) {
                case 1:
                    float miuiWallpaperSdkVersion = getMiuiWallpaperSdkVersion();
                    parcel2.writeNoException();
                    parcel2.writeFloat(miuiWallpaperSdkVersion);
                    return true;
                case 2:
                    int readInt = parcel.readInt();
                    String readString = parcel.readString();
                    String readString2 = parcel.readString();
                    ComponentName componentName3 = (ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR);
                    ArrayList arrayList = new ArrayList();
                    Map miuiWallpaper = setMiuiWallpaper(readInt, readString, readString2, componentName3, arrayList);
                    parcel2.writeNoException();
                    parcel2.writeMap(miuiWallpaper);
                    parcel2.writeStringList(arrayList);
                    return true;
                case 3:
                    turnOffFashionGallery(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    clearWallpaper(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    WallpaperColors miuiWallpaperColors = getMiuiWallpaperColors(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, miuiWallpaperColors, 1);
                    return true;
                case 6:
                    String miuiWallpaperType = getMiuiWallpaperType(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(miuiWallpaperType);
                    return true;
                case 7:
                    boolean z4 = false;
                    String readString3 = parcel.readString();
                    int readInt2 = parcel.readInt();
                    boolean z5 = parcel.readInt() != 0;
                    if (parcel.readInt() != 0) {
                        z4 = true;
                    }
                    String miuiWallpaperPath = getMiuiWallpaperPath(readString3, readInt2, z5, z4);
                    parcel2.writeNoException();
                    parcel2.writeString(miuiWallpaperPath);
                    return true;
                case 8:
                    ParcelFileDescriptor miuiWallpaperPreview = getMiuiWallpaperPreview(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, miuiWallpaperPreview, 1);
                    return true;
                case 9:
                    registerWallpaperChangeListener(IMiuiWallpaperManagerCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    unRegisterWallpaperChangeListener(IMiuiWallpaperManagerCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    Parcelable.Creator creator = RemoteViews.CREATOR;
                    setGalleryRemoteView((RemoteViews) _Parcel.readTypedObject(parcel, creator), (RemoteViews) _Parcel.readTypedObject(parcel, creator));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    String galleryJson = getGalleryJson(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(galleryJson);
                    return true;
                case 13:
                    int readInt3 = parcel.readInt();
                    String readString4 = parcel.readString();
                    String readString5 = parcel.readString();
                    ComponentName componentName4 = (ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR);
                    if (parcel.readInt() != 0) {
                        str = readString4;
                        componentName = componentName4;
                        z = true;
                    } else {
                        str = readString4;
                        componentName = componentName4;
                        z = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Map wallpaper = setWallpaper(readInt3, str, readString5, componentName, z, arrayList2);
                    parcel2.writeNoException();
                    parcel2.writeMap(wallpaper);
                    parcel2.writeStringList(arrayList2);
                    return true;
                case 14:
                    String lastMiuiWallpaperType = getLastMiuiWallpaperType(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(lastMiuiWallpaperType);
                    return true;
                case 15:
                    String miuiPresetWallpaperPath = getMiuiPresetWallpaperPath();
                    parcel2.writeNoException();
                    parcel2.writeString(miuiPresetWallpaperPath);
                    return true;
                case 16:
                    bindSystemUIProxy(IMiuiKeyguardWallpaperCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 17:
                    showWallpaperScreenOnAnim(parcel.readInt() != 0);
                    return true;
                case 18:
                    updateKeyguardWallpaperState(parcel.readInt() != 0);
                    return true;
                case 19:
                    updateKeyguardWallpaperRatio(parcel.readFloat(), parcel.readLong());
                    return true;
                case 20:
                    showWallpaperUnlockAnim();
                    return true;
                case 21:
                    int readInt4 = parcel.readInt();
                    String readString6 = parcel.readString();
                    boolean z6 = false;
                    String readString7 = parcel.readString();
                    ComponentName componentName5 = (ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR);
                    if (parcel.readInt() != 0) {
                        z2 = false;
                        z6 = true;
                    } else {
                        z2 = false;
                    }
                    if (parcel.readInt() != 0) {
                        str2 = readString6;
                        componentName2 = componentName5;
                        z3 = true;
                    } else {
                        str2 = readString6;
                        componentName2 = componentName5;
                        z3 = z2;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Map wallpaper2 = setWallpaper2(readInt4, str2, readString7, componentName2, z6, z3, arrayList3);
                    parcel2.writeNoException();
                    parcel2.writeMap(wallpaper2);
                    parcel2.writeStringList(arrayList3);
                    return true;
                case 22:
                    int wallpaperBlurColor = getWallpaperBlurColor(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(wallpaperBlurColor);
                    return true;
                case 23:
                    updateKeyguardWallpaperStateAnim(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), IRemoteAnimationFinishedCallback.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 24:
                    boolean isMiuiDefaultWallpaper = isMiuiDefaultWallpaper(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(isMiuiDefaultWallpaper ? 1 : 0);
                    return true;
                case 25:
                    String miuiDefaultWallpaperType = getMiuiDefaultWallpaperType(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(miuiDefaultWallpaperType);
                    return true;
                case 26:
                    int readInt5 = parcel.readInt();
                    String readString8 = parcel.readString();
                    ComponentName componentName6 = (ComponentName) _Parcel.readTypedObject(parcel, ComponentName.CREATOR);
                    ArrayList arrayList4 = new ArrayList();
                    Map wallpaper3 = setWallpaper3(readInt5, readString8, componentName6, arrayList4, (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeMap(wallpaper3);
                    parcel2.writeStringList(arrayList4);
                    return true;
                case 27:
                    changeMiuiWallpaperInfo(parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    return true;
                case 28:
                    clearWallpaperForPackage(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 29:
                    Map miuiWallpaperPalette = getMiuiWallpaperPalette(parcel.readInt(), parcel.readInt() != 0, parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    parcel2.writeMap(miuiWallpaperPalette);
                    return true;
                case 30:
                    Map miuiLockPartWallpaperIsDeep = getMiuiLockPartWallpaperIsDeep(parcel.readInt(), parcel.readInt() != 0, parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    parcel2.writeMap(miuiLockPartWallpaperIsDeep);
                    return true;
                case 31:
                    SurfaceControl surfaceControl = getSurfaceControl(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, surfaceControl, 1);
                    return true;
                case 32:
                    boolean supportDark = supportDark(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(supportDark ? 1 : 0);
                    return true;
                case 33:
                    boolean blurState = blurState(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(blurState ? 1 : 0);
                    return true;
                case 34:
                    boolean isMiuiWallpaperComponentUsing = isMiuiWallpaperComponentUsing(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(isMiuiWallpaperComponentUsing ? 1 : 0);
                    return true;
                case 35:
                    int effectId = getEffectId(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(effectId);
                    return true;
                case 36:
                    int miuiWallpaperSdkVersionCode = getMiuiWallpaperSdkVersionCode();
                    parcel2.writeNoException();
                    parcel2.writeInt(miuiWallpaperSdkVersionCode);
                    return true;
                case 37:
                    ParcelFileDescriptor miuiWallpaperRotationPreview = getMiuiWallpaperRotationPreview(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, miuiWallpaperRotationPreview, 1);
                    return true;
                case 38:
                    updateKeyguardWallpaperStateAnimBlock(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 39:
                    List videoDepthScreenshot = getVideoDepthScreenshot();
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, videoDepthScreenshot, 1);
                    return true;
                case 40:
                    Parcelable.Creator creator2 = Surface.CREATOR;
                    setLockscreenVideoSurface((Surface) _Parcel.readTypedObject(parcel, creator2), (Surface) _Parcel.readTypedObject(parcel, creator2));
                    parcel2.writeNoException();
                    return true;
                case 41:
                    setLocalVideoSurface((Surface) _Parcel.readTypedObject(parcel, Surface.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 42:
                    setLockscreenVideoSurfaceVisible(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 43:
                    controlVideoDepth(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 44:
                    updateVideoWallpaperFrame(parcel.readInt());
                    return true;
                case 45:
                    SurfaceControl bbqSurfaceControl = getBbqSurfaceControl(parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, bbqSurfaceControl, 1);
                    return true;
                case 46:
                    resetDesktopStatus();
                    parcel2.writeNoException();
                    return true;
                case 47:
                    Bundle bundle = (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR);
                    int readInt6 = parcel.readInt();
                    int[] iArr = readInt6 < 0 ? null : new int[readInt6];
                    changeDesktopEffectType(bundle, iArr);
                    parcel2.writeNoException();
                    parcel2.writeIntArray(iArr);
                    return true;
                case 48:
                    changeScrollWithScreen(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 49:
                    boolean couldSetEffectToDesktop = couldSetEffectToDesktop();
                    parcel2.writeNoException();
                    parcel2.writeInt(couldSetEffectToDesktop ? 1 : 0);
                    return true;
                case 50:
                    boolean supportEffectChange = supportEffectChange(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(supportEffectChange ? 1 : 0);
                    return true;
                case 51:
                    boolean isCanBeSeeStreaming = isCanBeSeeStreaming(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(isCanBeSeeStreaming ? 1 : 0);
                    return true;
                case 52:
                    List enablePreviewEffectList = getEnablePreviewEffectList(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeList(enablePreviewEffectList);
                    return true;
                case 53:
                    Bundle wallpaperInfo = getWallpaperInfo(parcel.readInt(), parcel.readString(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, wallpaperInfo, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        public static class Proxy implements IMiuiWallpaperManagerService {
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public float getMiuiWallpaperSdkVersion() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readFloat();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public String getMiuiWallpaperType(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public String getMiuiWallpaperPath(String str, int i, boolean z, boolean z2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public ParcelFileDescriptor getMiuiWallpaperPreview(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return (ParcelFileDescriptor) _Parcel.readTypedObject(obtain2, ParcelFileDescriptor.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void registerWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback, int i, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeStrongInterface(iMiuiWallpaperManagerCallback);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void unRegisterWallpaperChangeListener(IMiuiWallpaperManagerCallback iMiuiWallpaperManagerCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeStrongInterface(iMiuiWallpaperManagerCallback);
                    this.mRemote.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public String getGalleryJson(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Map setWallpaper(int i, String str, String str2, ComponentName componentName, boolean z, List list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    _Parcel.writeTypedObject(obtain, componentName, 0);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    HashMap readHashMap = obtain2.readHashMap(getClass().getClassLoader());
                    obtain2.readStringList(list);
                    return readHashMap;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback iMiuiKeyguardWallpaperCallback) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeStrongInterface(iMiuiKeyguardWallpaperCallback);
                    this.mRemote.transact(16, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Map setWallpaper2(int i, String str, String str2, ComponentName componentName, boolean z, boolean z2, List list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    _Parcel.writeTypedObject(obtain, componentName, 0);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    this.mRemote.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                    HashMap readHashMap = obtain2.readHashMap(getClass().getClassLoader());
                    obtain2.readStringList(list);
                    return readHashMap;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public boolean isMiuiDefaultWallpaper(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Map setWallpaper3(int i, String str, ComponentName componentName, List list, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, componentName, 0);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                    HashMap readHashMap = obtain2.readHashMap(getClass().getClassLoader());
                    obtain2.readStringList(list);
                    return readHashMap;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void changeMiuiWallpaperInfo(int i, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(27, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Map getMiuiWallpaperPalette(int i, boolean z, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeMap(map);
                    this.mRemote.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Map getMiuiLockPartWallpaperIsDeep(int i, boolean z, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeMap(map);
                    this.mRemote.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public boolean supportDark(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(32, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public boolean blurState(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(33, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public boolean isMiuiWallpaperComponentUsing(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public int getEffectId(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    this.mRemote.transact(35, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public int getMiuiWallpaperSdkVersionCode() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    this.mRemote.transact(36, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public List getVideoDepthScreenshot() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    this.mRemote.transact(39, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(Bitmap.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void setLockscreenVideoSurface(Surface surface, Surface surface2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    _Parcel.writeTypedObject(obtain, surface, 0);
                    _Parcel.writeTypedObject(obtain, surface2, 0);
                    this.mRemote.transact(40, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public void setLockscreenVideoSurfaceVisible(boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(42, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.miwallpaper.IMiuiWallpaperManagerService
            @lombok.SneakyThrows
            public Bundle getWallpaperInfo(int i, String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.miwallpaper.IMiuiWallpaperManagerService");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(53, obtain, obtain2, 0);
                    obtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(obtain2, Bundle.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        
        @Override
        public void changeDesktopEffectType(Bundle p0, int[] p1) {

        }
        @Override
        public void changeScrollWithScreen(boolean p0) {

        }
        @Override
        public void clearWallpaper(int p0) {

        }
        @Override
        public void clearWallpaperForPackage(int p0, String p1) {

        }
        @Override
        public void controlVideoDepth(int p0) {

        }
        @Override
        public boolean couldSetEffectToDesktop() {
        return false;
        }
        @Override
        public SurfaceControl getBbqSurfaceControl(int p0) {
        return null;
        }
        @Override
        public List getEnablePreviewEffectList(int p0) {
        return null;
        }
        @Override
        public String getLastMiuiWallpaperType(int p0) {
        return null;
        }
        @Override
        public String getMiuiDefaultWallpaperType(int p0) {
        return null;
        }
        @Override
        public String getMiuiPresetWallpaperPath() {
        return null;
        }
        @Override
        public WallpaperColors getMiuiWallpaperColors(int p0) {
        return null;
        }
        @Override
        public ParcelFileDescriptor getMiuiWallpaperRotationPreview(int p0, int p1) {
        return null;
        }
        @Override
        public SurfaceControl getSurfaceControl(int p0) {
        return null;
        }
        @Override
        public int getWallpaperBlurColor(int p0) {
        return 0;
        }
        @Override
        public boolean isCanBeSeeStreaming(boolean p0) {
        return false;
        }
        @Override
        public void resetDesktopStatus() {

        }
        @Override
        public void setGalleryRemoteView(RemoteViews p0, RemoteViews p1) {

        }
        @Override
        public void setLocalVideoSurface(Surface p0) {

        }
        @Override
        public Map setMiuiWallpaper(int p0, String p1, String p2, ComponentName p3, List p4) {
        return null;
        }
        @Override
        public void showWallpaperScreenOnAnim(boolean p0) {

        }
        @Override
        public void showWallpaperUnlockAnim() {

        }
        @Override
        public boolean supportEffectChange(int p0) {
        return false;
        }
        @Override
        public void turnOffFashionGallery(int p0) {

        }
        @Override
        public void updateKeyguardWallpaperRatio(float p0, long p1) {

        }
        @Override
        public void updateKeyguardWallpaperState(boolean p0) {

        }
        @Override
        public void updateKeyguardWallpaperStateAnim(boolean p0, boolean p1, int p2, IRemoteAnimationFinishedCallback p3) {

        }
        @Override
        public void updateKeyguardWallpaperStateAnimBlock(boolean p0, boolean p1, int p2) {

        }
        @Override
        public void updateVideoWallpaperFrame(int p0) {

        }
}
    }

    public static class _Parcel {
        public static Object readTypedObject(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void writeTypedObject(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            } else {
                parcel.writeInt(0);
            }
        }

        public static void writeTypedList(Parcel parcel, List list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                writeTypedObject(parcel, (Parcelable) list.get(i2), i);
            }
        }
    }
}
