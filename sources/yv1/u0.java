package yv1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class u0 implements w0 {

    /* renamed from: d */
    public final IBinder f439980d;

    public u0(IBinder iBinder) {
        this.f439980d = iBinder;
    }

    @Override // yv1.w0
    public m0 A9() {
        m0 k0Var;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
            this.f439980d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = l0.f439929d;
            if (strongBinder == null) {
                k0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTOnTaskEnd_AIDL");
                k0Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof m0)) ? new k0(strongBinder) : (m0) iInterfaceQueryLocalInterface;
            }
            return k0Var;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439980d;
    }

    @Override // yv1.w0
    public t0 getReqObj() {
        t0 r0Var;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
            this.f439980d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i16 = s0.f439971d;
            if (strongBinder == null) {
                r0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IExDeviceTaskReq_AIDL");
                r0Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof t0)) ? new r0(strongBinder) : (t0) iInterfaceQueryLocalInterface;
            }
            return r0Var;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
