package yv1;

import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class i implements a1 {

    /* renamed from: h */
    public static i f439910h;

    /* renamed from: e */
    public final x f439912e;

    /* renamed from: d */
    public final HashMap f439911d = new HashMap();

    /* renamed from: f */
    public final q3 f439913f = new b(this, i1.a().f439917b.getSerialTag());

    /* renamed from: g */
    public final Object f439914g = new Object();

    public i(x xVar) {
        this.f439912e = null;
        this.f439912e = xVar;
        f439910h = this;
    }

    public static boolean d(i iVar, long j16) {
        iVar.getClass();
        m2.j("MicroMsg.exdevice.BTDeviceManager", "startChannelImp deviceId = %d", Long.valueOf(j16));
        if (zv1.a.c("conneted_device", j16)) {
            m2.s("MicroMsg.exdevice.BTDeviceManager", "This deviceId is not call stop channel before startChannel, Call it", null);
            iVar.f(j16);
        }
        Java2CExDevice.LongWrapper longWrapper = new Java2CExDevice.LongWrapper();
        longWrapper.value = -1L;
        int iCreateChannelV2 = Java2CExDevice.createChannelV2(j16, longWrapper);
        x xVar = iVar.f439912e;
        if (iCreateChannelV2 != 0) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "Java2CExDevice.createChannelV2 Failed, ret = " + iCreateChannelV2, null);
            ((a2) xVar).e(j16, 1, 4, -1);
            return false;
        }
        m2.j("MicroMsg.exdevice.BTDeviceManager", "Create channel id is ok, deviceId = %d, channelId = %d", Long.valueOf(j16), Long.valueOf(longWrapper.value));
        iVar.f439911d.put(Long.valueOf(j16), Long.valueOf(longWrapper.value));
        m2.j("MicroMsg.exdevice.BTDeviceManager", "add the device to connected devices : [%d]", Long.valueOf(j16));
        if (!zv1.a.a("conneted_device", j16)) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "addToSharedPreferences failed!!!", null);
            ((a2) xVar).e(j16, 1, 4, -1);
            return false;
        }
        int iStartChannelServiceV2 = Java2CExDevice.startChannelServiceV2(longWrapper.value);
        if (iStartChannelServiceV2 == 0) {
            return true;
        }
        m2.e("MicroMsg.exdevice.BTDeviceManager", "Java2CExDevice.startChannelServiceV2 Failed, ret = " + iStartChannelServiceV2, null);
        ((a2) xVar).e(j16, 1, 4, -1);
        return false;
    }

    @Override // yv1.a1
    public void a(int i16, String str) {
        m2.j("MicroMsg.exdevice.BTDeviceManager", "------onScanError------ error code = %d, error msg = %s", Integer.valueOf(i16), Integer.valueOf(i16));
        if (this.f439913f.post(new a(this))) {
            return;
        }
        m2.e("MicroMsg.exdevice.BTDeviceManager", "onScanError: mHandler.post failed!!!", null);
    }

    @Override // yv1.a1
    public void b(String str, String str2, int i16, int i17, byte[] bArr) {
        d dVar = new d(str, str2, i17, bArr);
        q3 q3Var = this.f439913f;
        nh5.a.g(null, q3Var.sendMessage(q3Var.obtainMessage(1, 0, 0, dVar)));
    }

    @Override // yv1.a1
    public void c(int i16) {
        m2.j("MicroMsg.exdevice.BTDeviceManager", "******onScanFinished******aBluetoothVersion = " + i16, null);
        q3 q3Var = this.f439913f;
        nh5.a.g(null, q3Var.sendMessage(q3Var.obtainMessage(2, 0, 0, null)));
    }

    public final long e(long j16) {
        HashMap map = this.f439911d;
        if (!map.containsValue(Long.valueOf(j16))) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find DeviceInfo by channelId", null);
            return -1L;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (j16 == ((Long) entry.getValue()).longValue()) {
                return ((Long) entry.getKey()).longValue();
            }
        }
        nh5.a.g(null, false);
        return -1L;
    }

    public final boolean f(long j16) {
        m2.j("MicroMsg.exdevice.BTDeviceManager", "stopChannelImp deviceId = " + j16, null);
        m2.j("MicroMsg.exdevice.BTDeviceManager", "remove the device from connected devices : [%d]", Long.valueOf(j16));
        if (!zv1.a.d("conneted_device", j16)) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "removeFromSharedPreferences failed!!!", null);
        }
        HashMap map = this.f439911d;
        if (!map.containsKey(Long.valueOf(j16))) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find deviceId in the map", null);
            return false;
        }
        Java2CExDevice.stopChannelServiceV2(((Long) map.get(Long.valueOf(j16))).longValue());
        Java2CExDevice.destroyChannelV2(((Long) map.get(Long.valueOf(j16))).longValue());
        return true;
    }
}
