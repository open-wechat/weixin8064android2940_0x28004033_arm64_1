package yv1;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public abstract class s0 extends Binder implements t0 {

    /* renamed from: d */
    public static final /* synthetic */ int f439971d = 0;

    public s0() {
        attachInterface(this, "com.tencent.mm.plugin.exdevice.service.IExDeviceTaskReq_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.exdevice.service.IExDeviceTaskReq_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.exdevice.service.IExDeviceTaskReq_AIDL");
            return true;
        }
        if (i16 == 1) {
            long deviceId = ((aw1.p) this).getDeviceId();
            parcel2.writeNoException();
            parcel2.writeLong(deviceId);
        } else if (i16 == 2) {
            byte[] bArrB8 = ((aw1.p) this).B8();
            parcel2.writeNoException();
            parcel2.writeByteArray(bArrB8);
        } else if (i16 == 3) {
            int iDe = ((aw1.p) this).de();
            parcel2.writeNoException();
            parcel2.writeInt(iDe);
        } else if (i16 == 4) {
            short s16 = ((aw1.p) this).f10078e.f307297b;
            parcel2.writeNoException();
            parcel2.writeInt(s16);
        } else {
            if (i16 != 5) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            int iS5 = ((aw1.p) this).s5();
            parcel2.writeNoException();
            parcel2.writeInt(iS5);
        }
        return true;
    }
}
