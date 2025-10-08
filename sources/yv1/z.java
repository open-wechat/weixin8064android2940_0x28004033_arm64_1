package yv1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public abstract class z extends Binder implements a0 {

    /* renamed from: d */
    public static final /* synthetic */ int f440008d = 0;

    public z() {
        attachInterface(this, "com.tencent.mm.plugin.exdevice.service.IBTDeviceManager_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v14, types: [yv1.d0] */
    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        b0 b0Var;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.exdevice.service.IBTDeviceManager_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.exdevice.service.IBTDeviceManager_AIDL");
            return true;
        }
        kv1.b bVar = kv1.b.INVOKE_ONCE;
        j0 h0Var = null;
        g1 e1Var = null;
        d1 b1Var = null;
        j0 h0Var2 = null;
        z0 x0Var = null;
        q0 o0Var = null;
        d0 b0Var2 = null;
        w0 u0Var = null;
        int i18 = 0;
        i18 = 0;
        switch (i16) {
            case 1:
                boolean zQ7 = ((a2) this).Q7(parcel.readInt(), f0.c(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zQ7 ? 1 : 0);
                return true;
            case 2:
                boolean zW2 = ((a2) this).W2(parcel.readInt(), f0.c(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zW2 ? 1 : 0);
                return true;
            case 3:
                long[] jArrH3 = ((a2) this).h3();
                parcel2.writeNoException();
                parcel2.writeLongArray(jArrH3);
                return true;
            case 4:
                long j16 = parcel.readLong();
                int i19 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTOnStateChange_AIDL");
                    h0Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j0)) ? new h0(strongBinder) : (j0) iInterfaceQueryLocalInterface;
                }
                boolean zQb = ((a2) this).Qb(j16, i19, h0Var);
                parcel2.writeNoException();
                parcel2.writeInt(zQb ? 1 : 0);
                return true;
            case 5:
                boolean zRd = ((a2) this).Rd(parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(zRd ? 1 : 0);
                return true;
            case 6:
                parcel.readLong();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IExDeviceTask_AIDL");
                    u0Var = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof w0)) ? new u0(strongBinder2) : (w0) iInterfaceQueryLocalInterface2;
                }
                long jXg = ((a2) this).Xg(u0Var);
                parcel2.writeNoException();
                parcel2.writeLong(jXg);
                return true;
            case 8:
                long j17 = parcel.readLong();
                a2 a2Var = (a2) this;
                m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stopTask, task Id = %d", Long.valueOf(j17));
                if (j17 < 0) {
                    m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "taskId < 0", null);
                } else {
                    q3 q3Var = a2Var.f439874p;
                    if (q3Var.sendMessage(q3Var.obtainMessage(1, Long.valueOf(j17)))) {
                        kv1.c.c(bVar);
                        i18 = 1;
                    } else {
                        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage, message what = %d", 1);
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i18);
                return true;
            case 9:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTOnDeviceRequest_AIDL");
                    b0Var2 = (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof d0)) ? new b0(strongBinder3) : (d0) iInterfaceQueryLocalInterface3;
                }
                boolean zT4 = ((a2) this).t4(b0Var2);
                parcel2.writeNoException();
                parcel2.writeInt(zT4 ? 1 : 0);
                return true;
            case 10:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 == null) {
                    b0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTOnDeviceRequest_AIDL");
                    b0Var = (iInterfaceQueryLocalInterface4 == null || !(iInterfaceQueryLocalInterface4 instanceof d0)) ? new b0(strongBinder4) : (d0) iInterfaceQueryLocalInterface4;
                }
                m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "unRegistOnDeviceRequest", null);
                boolean zUnregister = ((a2) this).f439870i.unregister(b0Var);
                if (!zUnregister) {
                    m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListOnDeviceReq.unregister Failed!!!", null);
                }
                kv1.c.c(bVar);
                parcel2.writeNoException();
                parcel2.writeInt(zUnregister ? 1 : 0);
                return true;
            case 11:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IExDeviceInvoker_AIDL");
                    o0Var = (iInterfaceQueryLocalInterface5 == null || !(iInterfaceQueryLocalInterface5 instanceof q0)) ? new o0(strongBinder5) : (q0) iInterfaceQueryLocalInterface5;
                }
                ((a2) this).T5(o0Var);
                parcel2.writeNoException();
                return true;
            case 12:
                ((a2) this).m9(parcel.readLong(), parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            case 13:
                String string = parcel.readString();
                boolean z16 = parcel.readInt() != 0;
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IIBeaconCallback_AIDL");
                    x0Var = (iInterfaceQueryLocalInterface6 == null || !(iInterfaceQueryLocalInterface6 instanceof z0)) ? new x0(strongBinder6) : (z0) iInterfaceQueryLocalInterface6;
                }
                boolean zR7 = ((a2) this).r7(string, z16, x0Var);
                parcel2.writeNoException();
                parcel2.writeInt(zR7 ? 1 : 0);
                return true;
            case 14:
                boolean zPe = ((a2) this).pe(parcel.readInt(), f0.c(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zPe ? 1 : 0);
                return true;
            case 15:
                boolean zSd = ((a2) this).sd(parcel.readInt(), f0.c(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zSd ? 1 : 0);
                return true;
            case 16:
                long j18 = parcel.readLong();
                int i26 = parcel.readInt();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTOnStateChange_AIDL");
                    h0Var2 = (iInterfaceQueryLocalInterface7 == null || !(iInterfaceQueryLocalInterface7 instanceof j0)) ? new h0(strongBinder7) : (j0) iInterfaceQueryLocalInterface7;
                }
                boolean zFe = ((a2) this).Fe(j18, i26, h0Var2);
                parcel2.writeNoException();
                parcel2.writeInt(zFe ? 1 : 0);
                return true;
            case 17:
                boolean zDf = ((a2) this).df(parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(zDf ? 1 : 0);
                return true;
            case 18:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.ISimpleBTOnRecv_AIDL");
                    b1Var = (iInterfaceQueryLocalInterface8 == null || !(iInterfaceQueryLocalInterface8 instanceof d1)) ? new b1(strongBinder8) : (d1) iInterfaceQueryLocalInterface8;
                }
                boolean zYg = ((a2) this).Yg(b1Var);
                parcel2.writeNoException();
                parcel2.writeInt(zYg ? 1 : 0);
                return true;
            case 19:
                long j19 = parcel.readLong();
                byte[] bArrCreateByteArray = parcel.createByteArray();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.ISimpleBTOnSendEnd_AIDL");
                    e1Var = (iInterfaceQueryLocalInterface9 == null || !(iInterfaceQueryLocalInterface9 instanceof g1)) ? new e1(strongBinder9) : (g1) iInterfaceQueryLocalInterface9;
                }
                boolean zC9 = ((a2) this).c9(j19, bArrCreateByteArray, e1Var);
                parcel2.writeNoException();
                parcel2.writeInt(zC9 ? 1 : 0);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
