package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class b1 implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439883d;

    public b1(IBinder iBinder) {
        this.f439883d = iBinder;
    }

    @Override // yv1.d1
    public void T9(long j16, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.ISimpleBTOnRecv_AIDL");
            parcelObtain.writeLong(j16);
            parcelObtain.writeByteArray(bArr);
            this.f439883d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439883d;
    }
}
