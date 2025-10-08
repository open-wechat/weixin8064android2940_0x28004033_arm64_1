package yv1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class x0 implements z0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f440001d;

    public x0(IBinder iBinder) {
        this.f440001d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f440001d;
    }

    @Override // yv1.z0
    public void xg(double d16, int i16, int i17, byte[] bArr, double d17, int i18, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.exdevice.service.IIBeaconCallback_AIDL");
            parcelObtain.writeDouble(d16);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeDouble(d17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeString(str);
            this.f440001d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
