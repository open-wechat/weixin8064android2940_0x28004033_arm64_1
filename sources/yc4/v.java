package yc4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.model.c2;
import com.tencent.mm.plugin.voip.model.h0;
import com.tencent.mm.plugin.voip.model.i1;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.plugin.voip.model.j0;
import com.tencent.mm.plugin.voip.ui.s0;
import com.tencent.mm.plugin.voip.ui.t0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.concurrent.FutureTask;
import nt0.k8;
import nt0.w1;
import rg0.j1;

@cv4.b
/* loaded from: classes13.dex */
public class v extends bv4.w {

    /* renamed from: d */
    public final i2[] f434780d = {null};

    /* renamed from: e */
    public final id4.b[] f434781e = {null};

    /* renamed from: f */
    public final t0[] f434782f = {null};

    /* renamed from: g */
    public um0.n f434783g;

    public static id4.b aa() {
        if (!j1.a()) {
            throw new nt0.c();
        }
        id4.b[] bVarArr = ((v) n0.c(v.class)).f434781e;
        if (bVarArr[0] == null) {
            synchronized (bVarArr) {
                if (bVarArr[0] == null) {
                    bVarArr[0] = new id4.b();
                }
            }
        }
        return bVarArr[0];
    }

    public static t0 da() {
        if (!j1.a()) {
            throw new nt0.c();
        }
        t0[] t0VarArr = ((v) n0.c(v.class)).f434782f;
        if (t0VarArr[0] == null) {
            synchronized (t0VarArr) {
                if (t0VarArr[0] == null) {
                    t0VarArr[0] = new t0();
                }
            }
        }
        return t0VarArr[0];
    }

    public static i2 fa() {
        if (!j1.a()) {
            throw new nt0.c();
        }
        i2[] i2VarArr = ((v) n0.c(v.class)).f434780d;
        if (i2VarArr[0] == null) {
            synchronized (i2VarArr) {
                if (i2VarArr[0] == null) {
                    i2VarArr[0] = new i2();
                }
            }
        }
        return i2VarArr[0];
    }

    public static void ga(boolean z16) {
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_PUSH_BOOLEAN, Boolean.valueOf(z16));
        j1.u().d().i(true);
    }

    public static boolean ma() {
        return (w1.k() & 137438953472L) == 0;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        String str;
        super.onAccountInitialized(context);
        Object objM = j1.u().d().m(y2.USERINFO_VOIP_STATUS_PUSH_BOOLEAN, null);
        if (!j0.d() && objM != null && !((Boolean) objM).booleanValue()) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_VOIP_STATUS_VIDEO_MODE_BOOLEAN;
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) j1.u().d().m(y2.USERINFO_VOIP_STATUS_OUT_CALL_BOOLEAN, bool)).booleanValue();
            long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_VOIP_STATUS_BEFORE_TIME_LONG, 0)).longValue();
            String str2 = (String) j1.u().d().m(y2.USERINFO_VOIP_STATUS_TO_USER_STRING, null);
            m2.j("MicroMsg.SubCoreVoip", "voip message need push is %s,%s,%s,%s", Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), Long.valueOf(jLongValue), str2);
            if (zBooleanValue) {
                int i16 = i8.f183483g2;
                str = "voip_content_video";
            } else {
                int i17 = i8.f183483g2;
                str = "voip_content_voice";
            }
            c2.d(str2, str, zBooleanValue2 ? 1 : 0, 6, a3.f181960a.getString(R.string.kcp));
            ga(true);
        }
        fd4.f.f227957a.d();
        m2.j("MicroMsg.VoIPBubbleHelper", "checkCrashCgi: ", null);
        ((rd5.t0) rd5.t0.f344539d).g(h0.f166506d);
        tn.q qVar = tn.q.f365960a;
        tn.q.f365962c = true;
        m2.j("MicroMsg.PluginCamera", "initCameraNumbers start, useMMKVCache : true", null);
        tn.q.f365963d = new FutureTask(tn.o.f365958d);
        ((rd5.t0) rd5.t0.f344539d).g(tn.p.f365959d);
        ln0.g.f298824a = new FutureTask(ln0.e.f298822d);
        ((rd5.t0) rd5.t0.f344539d).g(ln0.f.f298823d);
        ((rd5.t0) rd5.t0.f344539d).g(new u(this));
        fa().getClass();
        um0.n nVar = new um0.n();
        this.f434783g = nVar;
        nVar.a();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(40);
        r2 r2VarD2 = j1.u().d();
        Boolean bool2 = Boolean.TRUE;
        boolean zBooleanValue3 = ((Boolean) r2VarD2.l(73217, bool2)).booleanValue();
        boolean zBooleanValue4 = ((Boolean) j1.u().d().l(73218, bool2)).booleanValue();
        boolean zB = ho.b.b();
        r2 r2VarD3 = j1.u().d();
        y2 y2Var2 = y2.USERINFO_VOIP_MSG_SOUND_DIFF_STAT_BOOLEAN_SYNC;
        boolean zBooleanValue5 = ((Boolean) r2VarD3.m(y2Var2, Boolean.FALSE)).booleanValue();
        m2.j("MicroMsg.SubCoreVoip", "voipSound: %s, voipAudioSound: %s, msgSound: %s, hasReport: %s", Boolean.valueOf(zBooleanValue3), Boolean.valueOf(zBooleanValue4), Boolean.valueOf(zB), Boolean.valueOf(zBooleanValue5));
        if (!zBooleanValue5) {
            boolean z16 = zBooleanValue3 || zBooleanValue4;
            if (z16 != zB) {
                if (z16 && !zB) {
                    g0.INSTANCE.idkeyStat(500L, 13L, 1L, false);
                } else if (!z16 && zB) {
                    g0.INSTANCE.idkeyStat(500L, 14L, 1L, false);
                }
            }
            j1.u().d().x(y2Var2, bool2);
        }
        if (vs4.c.a()) {
            s0 s0Var = s0.f166940a;
            if (vs4.c.a()) {
                m2.j("MicroMsg.VoipAutomatedTestSetupShell", "setup", null);
                s0.f166943d.alive();
            }
        }
        k8.a(1);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        boolean z16;
        q3 q3Var;
        q3 q3Var2;
        super.onAccountReleased(context);
        synchronized (this.f434782f) {
            z16 = false;
            if (this.f434782f[0] != null) {
                x3.h(new t(this));
            }
        }
        um0.n nVar = this.f434783g;
        if (nVar != null) {
            q3 q3Var3 = nVar.f374273c;
            if (q3Var3 != null) {
                q3Var3.removeCallbacksAndMessages(null);
            }
            q3 q3Var4 = nVar.f374273c;
            if (q3Var4 != null && !q3Var4.isQuit()) {
                z16 = true;
            }
            if (z16 && (q3Var2 = nVar.f374273c) != null) {
                q3Var2.post(new um0.m(nVar));
            }
        }
        fd4.f.f227957a.d();
        i1 i1Var = fa().f166574a.f166394a.A;
        if (i1Var != null && (q3Var = i1Var.f166564u) != null) {
            q3Var.quitSafely();
            i1Var.f166564u = null;
        }
        fa().R();
        s0 s0Var = s0.f166940a;
        m2.j("MicroMsg.VoipAutomatedTestSetupShell", "destroy", null);
        s0.f166943d.dead();
    }
}
