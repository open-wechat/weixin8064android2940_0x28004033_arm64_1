package yv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f439943e;

    public o(p pVar, long j16) {
        this.f439942d = pVar;
        this.f439943e = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        p pVar = this.f439942d;
        long j16 = this.f439943e;
        if (!pVar.f439949c.containsKey(Long.valueOf(j16))) {
            m2.s("MicroMsg.exdevice.BluetoothSDKAdapter", "the session not exist", null);
            return;
        }
        dj1.n nVar = pVar.f439947a;
        int iIntValue = ((Integer) pVar.f439950d.get(Long.valueOf(j16))).intValue();
        nVar.getClass();
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***Destroy Session*** aSessionId = " + j16 + " aBluetoothVersion" + iIntValue, null);
        if (iIntValue == 0) {
            aj1.j jVar = nVar.f211905b;
            if (jVar == null) {
                m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
                return;
            }
            m2.j("MicroMsg.exdevice.BluetoothLEManager", "------destroySession------ sessionId = %d", Long.valueOf(j16));
            nh5.a.g(null, jVar.f3914g);
            if (!jVar.c()) {
                m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport", null);
                return;
            }
            aj1.t tVar = (aj1.t) jVar.f3910c.remove(String.valueOf(j16));
            if (tVar == null) {
                m2.e("MicroMsg.exdevice.BluetoothLEManager", "Cannot find BluetoothLESession by sessionId(%d)", Long.valueOf(j16));
                return;
            } else {
                tVar.a();
                return;
            }
        }
        if (iIntValue != 1) {
            nh5.a.g(null, false);
            return;
        }
        cj1.e eVar = nVar.f211906c;
        if (eVar == null) {
            m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
            return;
        }
        m2.j("MicroMsg.exdevice.BluetoothChatManager", "------destroySession------ sessionId = %d", Long.valueOf(j16));
        nh5.a.g(null, eVar.f23999g);
        if (!eVar.a()) {
            m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC Unsupport!!!", null);
            return;
        }
        cj1.f fVar = (cj1.f) eVar.f23995c.remove(Long.valueOf(j16));
        nh5.a.g(null, fVar != null);
        fVar.a();
    }
}
