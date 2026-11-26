package com.miui.keyguardeditor;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/**
 * 锁屏编辑器对外暴露的编辑服务（编辑器进程 → 宿主/服务端）。
 *
 * <p>按 `decompile/apktool_full/smali_classes2/com/miui/keyguardeditor/IMiuiKeyguardEditorService*.smali`
 * 还原（AIDL 生成形态）。原 dex 里 R8 裁掉了两处未被引用的成员：
 *
 * <ul>
 *   <li>{@code $Stub$Proxy} 只剩 {@code mRemote} 与 {@code asBinder()}；
 *   <li>{@code $Default} 只剩 {@code asBinder()}（dex 里是非 abstract 类却不实现接口方法，
 *       属于 R8 裁剪后的非法形态，只有不会被实例化才不触发 AbstractMethodError）。
 * </ul>
 *
 * <p>这里按裁剪前的 AIDL 源码形态补全，保证可编译且语义与 dex 一致。
 * 调用方见 {@code com.miui.keyguard.editor.KeyguardEditorService}、
 * {@code com.miui.keyguard.editor.EditorServiceManager}。
 */
public interface IMiuiKeyguardEditorService extends IInterface {

    String DESCRIPTOR = "com.miui.keyguardeditor.IMiuiKeyguardEditorService";

    int TRANSACTION_registerCallback = IBinder.FIRST_CALL_TRANSACTION;
    int TRANSACTION_unregisterCallback = IBinder.FIRST_CALL_TRANSACTION + 1;
    int TRANSACTION_sendCommand = IBinder.FIRST_CALL_TRANSACTION + 2;

    void registerCallback(IMiuiKeyguardEditorCallback iMiuiKeyguardEditorCallback) throws RemoteException;

    void unregisterCallback() throws RemoteException;

    void sendCommand(String str, Bundle bundle) throws RemoteException;

    /** 空实现基类，服务端按需覆写。 */
    class Default implements IMiuiKeyguardEditorService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void registerCallback(IMiuiKeyguardEditorCallback iMiuiKeyguardEditorCallback) throws RemoteException {
        }

        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void unregisterCallback() throws RemoteException {
        }

        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
        public void sendCommand(String str, Bundle bundle) throws RemoteException {
        }
    }

    abstract class Stub extends Binder implements IMiuiKeyguardEditorService {

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static IMiuiKeyguardEditorService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface instanceof IMiuiKeyguardEditorService) {
                return (IMiuiKeyguardEditorService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            if (i == TRANSACTION_registerCallback) {
                registerCallback(IMiuiKeyguardEditorCallback.Stub.asInterface(parcel.readStrongBinder()));
            } else if (i == TRANSACTION_unregisterCallback) {
                unregisterCallback();
            } else if (i == TRANSACTION_sendCommand) {
                sendCommand(parcel.readString(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        /** 原 dex 中该类为 package-private。 */
        static class Proxy implements IMiuiKeyguardEditorService {

            public IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
            public void registerCallback(IMiuiKeyguardEditorCallback iMiuiKeyguardEditorCallback) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel reply = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(DESCRIPTOR);
                    obtain.writeStrongInterface(iMiuiKeyguardEditorCallback);
                    this.mRemote.transact(TRANSACTION_registerCallback, obtain, reply, 0);
                    reply.readException();
                } finally {
                    reply.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
            public void unregisterCallback() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel reply = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(DESCRIPTOR);
                    this.mRemote.transact(TRANSACTION_unregisterCallback, obtain, reply, 0);
                    reply.readException();
                } finally {
                    reply.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorService
            public void sendCommand(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel reply = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(DESCRIPTOR);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(TRANSACTION_sendCommand, obtain, reply, 0);
                    reply.readException();
                } finally {
                    reply.recycle();
                    obtain.recycle();
                }
            }
        }
    }

    /** AIDL 为 Bundle 参数生成的 typed-object 读写辅助。 */
    class _Parcel {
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
