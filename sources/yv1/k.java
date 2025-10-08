package yv1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f439923e;

    public k(p pVar, int i16) {
        this.f439922d = pVar;
        this.f439923e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zD;
        dj1.n nVar = this.f439922d.f439947a;
        nVar.getClass();
        StringBuilder sb6 = new StringBuilder("***stopScan*** aBluetoothVersion = ");
        int i16 = this.f439923e;
        sb6.append(i16);
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", sb6.toString(), null);
        boolean z16 = true;
        if (i16 != 0) {
            if (i16 != 1) {
                nh5.a.g(null, false);
            } else {
                cj1.e eVar = nVar.f211906c;
                if (eVar == null) {
                    m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
                } else {
                    zD = eVar.b(false);
                }
            }
            zD = false;
        } else {
            aj1.j jVar = nVar.f211905b;
            if (jVar == null) {
                m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
                zD = false;
            } else {
                zD = jVar.d(false, new int[0]);
            }
        }
        if (!zD) {
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "mBTSDKMrg.stopScan failed!!!", null);
            z16 = false;
        }
        if (z16) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "instance.stopScanImp failed!!!", null);
    }
}
