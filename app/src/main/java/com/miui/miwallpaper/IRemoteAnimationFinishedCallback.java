package com.miui.miwallpaper;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public interface IRemoteAnimationFinishedCallback extends IInterface {

    public static class Default implements IRemoteAnimationFinishedCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    
        @Override
        public void onAnimationFinished() {

        }
}

    void onAnimationFinished();

    public static abstract class Stub extends Binder implements IRemoteAnimationFinishedCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static IRemoteAnimationFinishedCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.miui.miwallpaper.IRemoteAnimationFinishedCallback");
            if (queryLocalInterface != null && (queryLocalInterface instanceof IRemoteAnimationFinishedCallback)) {
                return (IRemoteAnimationFinishedCallback) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.miui.miwallpaper.IRemoteAnimationFinishedCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.miui.miwallpaper.IRemoteAnimationFinishedCallback");
                return true;
            }
            if (i == 1) {
                onAnimationFinished();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        public static class Proxy implements IRemoteAnimationFinishedCallback {
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }
        
        @Override
        public void onAnimationFinished() {

        }
}
    }
}
