package yv1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f439932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f439933f;

    public m(p pVar, long j16, byte[] bArr) {
        this.f439931d = pVar;
        this.f439932e = j16;
        this.f439933f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zSendMessage;
        p pVar = this.f439931d;
        long j16 = this.f439932e;
        byte[] bArr = this.f439933f;
        nh5.a.g(null, pVar.f439950d.containsKey(Long.valueOf(j16)));
        dj1.n nVar = pVar.f439947a;
        int iIntValue = ((Integer) pVar.f439950d.get(Long.valueOf(j16))).intValue();
        nVar.getClass();
        nh5.a.d(null, bArr);
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***SendData*** sessionId = " + j16 + "bluetoothVersion = " + iIntValue, null);
        if (iIntValue != 0) {
            zSendMessage = true;
            if (iIntValue != 1) {
                nh5.a.g(null, false);
            } else {
                cj1.e eVar = nVar.f211906c;
                if (eVar == null) {
                    m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
                } else {
                    m2.j("MicroMsg.exdevice.BluetoothChatManager", "writeData to: " + j16, null);
                    nh5.a.g(null, eVar.f23999g);
                    if (eVar.a()) {
                        cj1.f fVar = (cj1.f) eVar.f23995c.get(Long.valueOf(j16));
                        nh5.a.g(null, fVar != null);
                        fVar.getClass();
                        m2.j("MicroMsg.exdevice.BluetoothChatSession", "write", null);
                        cj1.j jVar = fVar.f24005e;
                        if (jVar != null) {
                            m2.j("MicroMsg.exdevice.SendThread", "------write------buffer length = %d", Integer.valueOf(bArr.length));
                            if (jVar.f24020d == null) {
                                m2.e("MicroMsg.exdevice.SendThread", "Send thread has been close. Send data abort", null);
                            } else {
                                synchronized (jVar) {
                                    jVar.f24022f.add(bArr);
                                    jVar.notify();
                                }
                            }
                        }
                    } else {
                        m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC Unsupport!!!", null);
                    }
                }
            }
            zSendMessage = false;
        } else {
            aj1.j jVar2 = nVar.f211905b;
            if (jVar2 == null) {
                m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
            } else {
                m2.j("MicroMsg.exdevice.BluetoothLEManager", "------writeData------ sessionId = %d, data length = %d", Long.valueOf(j16), Integer.valueOf(bArr.length));
                nh5.a.g(null, jVar2.f3914g);
                if (jVar2.c()) {
                    aj1.t tVar = (aj1.t) jVar2.f3910c.get(String.valueOf(j16));
                    if (tVar == null) {
                        m2.s("MicroMsg.exdevice.BluetoothLEManager", "session is null, may be this session is closed", null);
                    } else {
                        m2.j("MicroMsg.exdevice.BluetoothLESession", "------writeData------length = %d", Integer.valueOf(bArr.length));
                        ew1.i.a(bArr);
                        q3 q3Var = tVar.f3960i;
                        zSendMessage = q3Var.sendMessage(q3Var.obtainMessage(3, bArr));
                    }
                } else {
                    m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport", null);
                }
            }
            zSendMessage = false;
        }
        if (!zSendMessage) {
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "mBTSDKMrg.sendData failed!!!", null);
            pVar.d(j16, false);
        }
        if (zSendMessage) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "instance.sendDataImp failed!!!", null);
    }
}
