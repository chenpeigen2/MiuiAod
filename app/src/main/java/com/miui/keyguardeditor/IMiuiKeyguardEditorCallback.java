package com.miui.keyguardeditor;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/**
 * 锁屏编辑器 → 编辑器进程的命令回调。
 *
 * <p>按 `decompile/apktool_full/smali_classes2/com/miui/keyguardeditor/IMiuiKeyguardEditorCallback*.smali`
 * 还原（AIDL 生成形态）。原 dex 里 {@code $Stub$Proxy} 的 {@code sendCommand} 仍保留完整实现，
 * 说明 R8 只裁掉了 {@code IMiuiKeyguardEditorService$Stub$Proxy} 里未被引用的代理方法，
 * 本文件按裁剪前的 AIDL 代码给出，便于阅读与二次编译。
 */
public interface IMiuiKeyguardEditorCallback extends IInterface {

    String DESCRIPTOR = "com.miui.keyguardeditor.IMiuiKeyguardEditorCallback";

    int TRANSACTION_sendCommand = IBinder.FIRST_CALL_TRANSACTION;

    void sendCommand(String str, Bundle bundle) throws RemoteException;

    /** 空实现，供服务端选择性覆写（AIDL {@code --stub_only} 之外的标准 Default 形态）。 */
    class Default implements IMiuiKeyguardEditorCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorCallback
        public void sendCommand(String str, Bundle bundle) throws RemoteException {
        }
    }

    abstract class Stub extends Binder implements IMiuiKeyguardEditorCallback {

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }


        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
        public static IMiuiKeyguardEditorCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface instanceof IMiuiKeyguardEditorCallback) {
                return (IMiuiKeyguardEditorCallback) queryLocalInterface;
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
            if (i == TRANSACTION_sendCommand) {
                sendCommand(parcel.readString(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /** 原 dex 中该类为 package-private，构造器仅 {@code Proxy(IBinder)}。 */
        static class Proxy implements IMiuiKeyguardEditorCallback {

            public IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.keyguardeditor.IMiuiKeyguardEditorCallback
            public void sendCommand(String str, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(DESCRIPTOR);
                    obtain.writeString(str);
                    _Parcel.writeTypedObject(obtain, bundle, 0);
                    this.mRemote.transact(TRANSACTION_sendCommand, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }

    /** AIDL 为 Bundle 参数生成的 typed-object 读写辅助（对应 dex 里的 {@code $Stub$Proxy} 静态桥）。 */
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
