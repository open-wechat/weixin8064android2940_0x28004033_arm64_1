package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class e0 implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f439896d;

    public e0(IBinder iBinder) {
        this.f439896d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f439896d;
    }

    @Override // yv1.g0
    public void i6(int i16, int i17, String str, String str2, String str3, int i18, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IBTOnScanCallback_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            parcelObtain.writeInt(i18);
            parcelObtain.writeByteArray(bArr);
            this.f439896d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
