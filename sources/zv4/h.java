package zv4;

import bv4.n0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import rd5.t0;
import rg0.j1;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static long f447710d;

    /* renamed from: e, reason: collision with root package name */
    public static long f447711e;

    static {
        String str;
        ((my2.v) ((y20.r) n0.c(y20.r.class))).Fa("BIZ_TYPE_UDR", new e());
        String strI = w6.i(q7.b("UDRPath"), true);
        if (x8.K0(strI)) {
            str = null;
        } else {
            str = strI + "/resource";
        }
        if (str == null || !w6.v(str)) {
            return;
        }
        w6.u(str);
    }

    public h() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(zv4.h r17) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zv4.h.b(zv4.h):void");
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ActivateEvent event = (ActivateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (event.f51310g.f212526a) {
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.UDRCheckerListener", "callback fail. account not ready.", null);
            return false;
        }
        if (f447711e == 0) {
            Object objM = j1.u().d().m(y2.USERINFO_UDR_CLEAN_LAST_TIME_LONG, 0L);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
            f447711e = ((Long) objM).longValue();
        }
        if (f447710d == 0) {
            Object objM2 = j1.u().d().m(y2.USERINFO_UDR_CHECK_LAST_TIME_LONG, 0L);
            kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.Long");
            f447710d = ((Long) objM2).longValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - f447710d;
        if (j16 >= 60000) {
            m2.j("MicroMsg.UDRCheckerListener", "It's time to update udr pkg.", null);
            f447710d = jCurrentTimeMillis;
            j1.u().d().x(y2.USERINFO_UDR_CHECK_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
            ((t0) t0.f344539d).h(new f(this), "UDRUpdate");
        } else {
            m2.j("MicroMsg.UDRCheckerListener", "It's not time to update udr. please wait %d miniute", Long.valueOf((60000 - j16) / 60000));
        }
        long j17 = jCurrentTimeMillis - f447711e;
        if (j17 < 86400000) {
            m2.j("MicroMsg.UDRCheckerListener", "It's not time to clean udr. please wait %d hour", Long.valueOf((86400000 - j17) / 3600000));
            return false;
        }
        m2.j("MicroMsg.UDRCheckerListener", "It's time to clean udr pkg.", null);
        f447711e = jCurrentTimeMillis;
        j1.u().d().x(y2.USERINFO_UDR_CLEAN_LAST_TIME_LONG, Long.valueOf(jCurrentTimeMillis));
        ((t0) t0.f344539d).h(new g(this), "UDRClean");
        return false;
    }
}
