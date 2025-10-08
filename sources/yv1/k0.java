package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class k0 implements m0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439924d;

    public k0(IBinder iBinder) {
        this.f439924d = iBinder;
    }

    @Override // yv1.m0
    public void Te(long j16, int i16, int i17, String str, w0 w0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IBTOnTaskEnd_AIDL");
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(w0Var);
            this.f439924d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439924d;
    }
}
