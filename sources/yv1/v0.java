package yv1;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public abstract class v0 extends Binder implements w0 {
    public v0() {
        attachInterface(this, "com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
            return true;
        }
        if (i16 == 1) {
            t0 reqObj = ((aw1.o) this).getReqObj();
            parcel2.writeNoException();
            parcel2.writeStrongInterface(reqObj);
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            m0 m0VarA9 = ((aw1.o) this).A9();
            parcel2.writeNoException();
            parcel2.writeStrongInterface(m0VarA9);
        }
        return true;
    }
}
