package yv1;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f439939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f439940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2 f439941f;

    public n1(a2 a2Var, int i16, g0 g0Var) {
        this.f439941f = a2Var;
        this.f439939d = i16;
        this.f439940e = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        a2 a2Var = this.f439941f;
        g0 g0Var = this.f439940e;
        boolean z17 = false;
        if (g0Var == null) {
            a2Var.getClass();
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Error parameter: null == aCallback !!!", null);
        } else {
            a2Var.f439866e.getClass();
            m2.j("MicroMsg.exdevice.BTDeviceManager", "------stopScan------", null);
            int i16 = this.f439939d;
            m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---stopScan--- aBluetoothVersion = %d", Integer.valueOf(i16));
            p pVarB = p.b();
            boolean zPost = pVarB.f439951e.post(new k(pVarB, i16));
            if (!zPost) {
                m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "stopScan: instance.mHandler.post failed!!!", null);
            }
            if (zPost) {
                z16 = true;
            } else {
                m2.e("MicroMsg.exdevice.BTDeviceManager", "BluetoothSDKAdapter.stopScan Failed!!!", null);
                z16 = false;
            }
            if (!z16) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mBTDeviceMrg.stopScan Failed!!!", null);
                try {
                    g0Var.i6(0, -1, "stopScanImp: mBTDeviceMrg.stopScan failed!!!", "", "", 0, null);
                } catch (RemoteException e16) {
                    m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stopScanImp: aCallback.onScanCallback failed!!!, %s", e16.getMessage());
                    m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e16, "", new Object[0]);
                }
            }
            if (!a2Var.j(g0Var)) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "unRegistScanCallback failed!!!", null);
            }
            z17 = z16;
        }
        if (z17) {
            return;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stopScanImp failed!!!", null);
    }
}
