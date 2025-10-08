package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class h0 implements j0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439906d;

    public h0(IBinder iBinder) {
        this.f439906d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439906d;
    }

    @Override // yv1.j0
    public void u6(long j16, int i16, int i17, int i18, long j17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IBTOnStateChange_AIDL");
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeLong(j17);
            this.f439906d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
