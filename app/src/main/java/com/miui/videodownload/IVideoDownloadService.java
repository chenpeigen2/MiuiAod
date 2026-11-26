package com.miui.videodownload;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Parcelable;
import com.miui.videodownload.IVideoDownloadCallback;

/* loaded from: classes2.dex */
public interface IVideoDownloadService extends IInterface {

    public static class Default implements IVideoDownloadService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.videodownload.IVideoDownloadService
        public void pauseDownload(Bundle bundle) throws RemoteException {
        }

        @Override // com.miui.videodownload.IVideoDownloadService
        public void registerCallback(IVideoDownloadCallback iVideoDownloadCallback) throws RemoteException {
        }

        @Override // com.miui.videodownload.IVideoDownloadService
        public void startDownload(Bundle bundle) throws RemoteException {
        }

        @Override // com.miui.videodownload.IVideoDownloadService
        public void unregisterCallback() throws RemoteException {
        }
    }

    void pauseDownload(Bundle bundle) throws RemoteException;

    void registerCallback(IVideoDownloadCallback iVideoDownloadCallback) throws RemoteException;

    void startDownload(Bundle bundle) throws RemoteException;

    void unregisterCallback() throws RemoteException;

    public static abstract class Stub extends Binder implements IVideoDownloadService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static IVideoDownloadService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.miui.videodownload.IVideoDownloadService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof IVideoDownloadService)) {
                return (IVideoDownloadService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.miui.videodownload.IVideoDownloadService");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.miui.videodownload.IVideoDownloadService");
                return true;
            }
            if (i == 1) {
                registerCallback(IVideoDownloadCallback.Stub.asInterface(parcel.readStrongBinder()));
            } else if (i == 2) {
                unregisterCallback();
            } else if (i == 3) {
                startDownload((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
            } else if (i == 4) {
                pauseDownload((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        public static class Proxy implements IVideoDownloadService {
            public IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.videodownload.IVideoDownloadService
            public void registerCallback(IVideoDownloadCallback iVideoDownloadCallback) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.videodownload.IVideoDownloadService");
                    obtain.writeStrongInterface(iVideoDownloadCallback);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.miui.videodownload.IVideoDownloadService
            public void unregisterCallback() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.videodownload.IVideoDownloadService");
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.miui.videodownload.IVideoDownloadService
            public void startDownload(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.videodownload.IVideoDownloadService");
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.miui.videodownload.IVideoDownloadService
            public void pauseDownload(Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.miui.videodownload.IVideoDownloadService");
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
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
    }
}
