package yv1;

import com.tencent.mm.autogen.events.ExDeviceIBeaconRangingResultEvent;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g6;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class u extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public static final u f439979d = new u();

    public boolean c(String str, boolean z16) {
        m2.j("MicroMsg.exdevice.ExdeviceIBeaconManager", "ranging, uuid = %s, op = %s", str, String.valueOf(z16));
        if (str == null) {
            m2.e("MicroMsg.exdevice.ExdeviceIBeaconManager", "uuid is null", null);
            return false;
        }
        if (h1.c().f93461a != null) {
            return ((k1) h1.c().f93461a).a(str, z16, this);
        }
        m2.e("MicroMsg.exdevice.ExdeviceIBeaconManager", "MMExDeviceCore.getTaskQueue().getDispatcher() is null !!!now retry invoke doTaskAfterServiceStarted!", null);
        com.tencent.mm.plugin.exdevice.model.d0 d0VarFa = l3.fa();
        t tVar = new t(this, str, z16);
        r rVar = d0VarFa.f93320a;
        if (rVar == null || !rVar.f439964e) {
            if (d0VarFa.f93320a == null) {
                d0VarFa.f93320a = new r();
            }
            r rVar2 = d0VarFa.f93320a;
            rVar2.f439963d = new com.tencent.mm.plugin.exdevice.model.s(d0VarFa, 0, tVar);
            rVar2.a(a3.f181960a);
        } else {
            r rVar3 = d0VarFa.f93320a;
            if (rVar3.f439964e) {
                tVar.run();
            } else {
                synchronized (rVar3.f439965f) {
                    ((LinkedList) rVar3.f439965f).add(tVar);
                }
            }
        }
        return false;
    }

    @Override // yv1.z0
    public void xg(double d16, int i16, int i17, byte[] bArr, double d17, int i18, String str) {
        ew1.i.a(bArr);
        ExDeviceIBeaconRangingResultEvent exDeviceIBeaconRangingResultEvent = new ExDeviceIBeaconRangingResultEvent();
        String strA = ew1.i.a(bArr);
        if (strA.length() >= 32) {
            strA = strA.substring(0, 8) + "-" + strA.substring(8, 12) + "-" + strA.substring(12, 16) + "-" + strA.substring(16, 20) + "-" + strA.substring(20);
        }
        g6 g6Var = exDeviceIBeaconRangingResultEvent.f51492g;
        g6Var.f212908a = strA;
        g6Var.f212911d = d16;
        g6Var.f212909b = i16;
        g6Var.f212910c = i17;
        g6Var.getClass();
        g6Var.getClass();
        g6Var.getClass();
        exDeviceIBeaconRangingResultEvent.e();
    }
}
