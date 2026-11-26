package com.miui.videodownload;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public interface IVideoDownloadCallback extends IInterface {

    public static class Default implements IVideoDownloadCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    
        @Override
        public void onDownloadstatechanged(int p0, Bundle p1) {

        }
}

    void onDownloadstatechanged(int i, Bundle bundle);

    public static abstract class Stub extends Binder implements IVideoDownloadCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "com.miui.videodownload.IVideoDownloadCallback");
        }

        public static IVideoDownloadCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.miui.videodownload.IVideoDownloadCallback");
            if (queryLocalInterface != null && (queryLocalInterface instanceof IVideoDownloadCallback)) {
                return (IVideoDownloadCallback) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.miui.videodownload.IVideoDownloadCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.miui.videodownload.IVideoDownloadCallback");
                return true;
            }
            if (i == 1) {
                onDownloadstatechanged(parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        public static class Proxy implements IVideoDownloadCallback {
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }
        
        @Override
        public void onDownloadstatechanged(int p0, Bundle p1) {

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
    }
}
