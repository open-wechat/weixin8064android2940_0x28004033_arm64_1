package yv1;

import android.os.Looper;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.Vector;

/* loaded from: classes10.dex */
public class p implements dj1.o {

    /* renamed from: f, reason: collision with root package name */
    public static p f439946f;

    /* renamed from: a, reason: collision with root package name */
    public dj1.n f439947a;

    /* renamed from: b, reason: collision with root package name */
    public final Vector f439948b = new Vector();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f439949c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f439950d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final q3 f439951e = new q3(i1.a().f439917b.getSerialTag());

    public p() {
        this.f439947a = null;
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "now thread id : %d, main thread is : %d", Long.valueOf(Thread.currentThread().getId()), Long.valueOf(Looper.getMainLooper().getThread().getId()));
        this.f439947a = new dj1.n(a3.f181960a, this, i1.a().f439917b);
    }

    public static boolean a(p pVar, int i16, a1 a1Var, int[] iArr) {
        if (a1Var == null) {
            pVar.getClass();
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "Error parameter: null == aCallback", null);
            throw new IllegalArgumentException("scanImp: null == aCallback");
        }
        if (iArr == null ? pVar.f439947a.c(i16, new int[0]) : pVar.f439947a.c(i16, iArr)) {
            pVar.f439948b.add(a1Var);
            return true;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "mBTSDKMrg.scan failed!!!", null);
        a1Var.a(-1, "scanImp: mBTSDKMrg.scan failed!!!");
        return false;
    }

    public static p b() {
        p pVar = f439946f;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p();
        f439946f = pVar2;
        return pVar2;
    }

    public void c(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---onConnected--- sessionId = " + j16 + "Connected = " + z16, null);
        if (z16) {
            Java2CExDevice.onBluetoothConnectedV2(j16);
        } else {
            Java2CExDevice.onBluetoothDisconnectedV2(j16);
        }
    }

    public void d(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---onSend--- sessionId = " + j16 + "success = " + z16, null);
        if (z16) {
            Java2CExDevice.onBluetoothSendDataCompletedV2(j16);
        } else {
            Java2CExDevice.onBluetoothErrorV2(j16, 0);
        }
    }
}
