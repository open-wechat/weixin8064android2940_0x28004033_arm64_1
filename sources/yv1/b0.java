package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class b0 implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439882d;

    public b0(IBinder iBinder) {
        this.f439882d = iBinder;
    }

    @Override // yv1.d0
    public void F4(int i16, long j16, int i17, int i18, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IBTOnDeviceRequest_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeLong(j16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeByteArray(bArr);
            this.f439882d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439882d;
    }
}
