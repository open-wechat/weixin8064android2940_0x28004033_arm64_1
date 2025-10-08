package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class e1 implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439897d;

    public e1(IBinder iBinder) {
        this.f439897d = iBinder;
    }

    @Override // yv1.g1
    public void I3(long j16, int i16, int i17, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.ISimpleBTOnSendEnd_AIDL");
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            this.f439897d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439897d;
    }
}
