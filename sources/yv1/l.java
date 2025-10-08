package yv1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f439927e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f439928f;

    public l(p pVar, long j16, long j17) {
        this.f439926d = pVar;
        this.f439927e = j16;
        this.f439928f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        long j16 = this.f439927e;
        long j17 = this.f439928f;
        p pVar = this.f439926d;
        HashMap map = pVar.f439949c;
        if (map.containsKey(Long.valueOf(j16))) {
            pVar.f439947a.b(j16, j17, ((Integer) map.get(Long.valueOf(j16))).intValue());
            return;
        }
        HashMap map2 = i1.a().f439916a;
        if (map2.containsKey(Long.valueOf(j16))) {
            iIntValue = ((Integer) map2.get(Long.valueOf(j16))).intValue();
        } else {
            m2.e("MicroMsg.exdevice.MMExDevicePushCore", "getBluetoothVersionByDeviceId Failed!!! Cannot find BLuetoothVersion by DeviceInfo(%d)", Long.valueOf(j16));
            iIntValue = -1;
        }
        boolean z16 = true;
        nh5.a.g(null, -1 != iIntValue);
        String strF = ew1.i.f(j16);
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "insertDeviceIdTypeMap deviceid = %s, BTVersion = %d", strF, Integer.valueOf(iIntValue));
        nh5.a.d(null, strF);
        if (1 != iIntValue && iIntValue != 0) {
            z16 = false;
        }
        nh5.a.g(null, z16);
        long jH = ew1.i.h(strF);
        if (!map.containsKey(Long.valueOf(jH))) {
            map.put(Long.valueOf(jH), Integer.valueOf(iIntValue));
        }
        pVar.f439947a.b(j16, j17, iIntValue);
    }
}
