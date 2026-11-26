package com.miui.miwallpaper.keyguard;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback;

/* loaded from: classes2.dex */
public interface IMiuiKeyguardWallpaperService extends IInterface {

    public static class Default implements IMiuiKeyguardWallpaperService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    
        @Override
        public void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback p0) {

        }
        @Override
        public void showWallpaperScreenOnAnim(boolean p0) {

        }
        @Override
        public void showWallpaperUnlockAnim() {

        }
        @Override
        public void updateKeyguardWallpaperRatio(float p0, long p1) {

        }
        @Override
        public void updateKeyguardWallpaperState(boolean p0) {

        }
}

    void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback iMiuiKeyguardWallpaperCallback);

    void showWallpaperScreenOnAnim(boolean z);

    void showWallpaperUnlockAnim();

    void updateKeyguardWallpaperRatio(float f, long j);

    void updateKeyguardWallpaperState(boolean z);

    public static abstract class Stub extends Binder implements IMiuiKeyguardWallpaperService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService");
                return true;
            }
            if (i != 1) {
                if (i == 2) {
                    showWallpaperScreenOnAnim(parcel.readInt() != 0);
                } else if (i == 3) {
                    updateKeyguardWallpaperState(parcel.readInt() != 0);
                } else if (i == 4) {
                    updateKeyguardWallpaperRatio(parcel.readFloat(), parcel.readLong());
                } else if (i == 5) {
                    showWallpaperUnlockAnim();
                } else {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                bindSystemUIProxy(IMiuiKeyguardWallpaperCallback.Stub.asInterface(parcel.readStrongBinder()));
            }
            return true;
        }

        public static class Proxy implements IMiuiKeyguardWallpaperService {
            public IBinder mRemote;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }
        
        @Override
        public void bindSystemUIProxy(IMiuiKeyguardWallpaperCallback p0) {

        }
        @Override
        public void showWallpaperScreenOnAnim(boolean p0) {

        }
        @Override
        public void showWallpaperUnlockAnim() {

        }
        @Override
        public void updateKeyguardWallpaperRatio(float p0, long p1) {

        }
        @Override
        public void updateKeyguardWallpaperState(boolean p0) {

        }
}
    }
}
