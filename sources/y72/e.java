package y72;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import pp2.eb;
import wq4.jp1;
import x52.c2;
import zd2.x0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public static final e f432722a = new e();

    public final boolean a(eb feedData) {
        kotlin.jvm.internal.o.g(feedData, "feedData");
        jp1 jp1Var = feedData.f329439d;
        if (jp1Var == null) {
            return false;
        }
        m2.j("FinderFluentSwitchABTes", "isFluentEnable finderObject liveId: " + jp1Var.getLong(0), null);
        return f432722a.b(jp1Var);
    }

    public final boolean b(jp1 liveinfo) {
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(liveinfo, "liveinfo");
        m2.j("FinderFluentSwitchABTes", "isFluentEnable finderObject liveId: " + liveinfo.getLong(0), null);
        long j16 = liveinfo.getLong(0);
        m2.j("FinderFluentSwitchABTes", "isFluentEnable finderObject liveId: " + j16, null);
        if (j16 == 0) {
            return false;
        }
        tb2.e eVar = tb2.e.f363001m;
        return eVar != null && (jp1Var = ((x0) eVar.a(x0.class)).f444317q) != null && (j16 > jp1Var.getLong(0) ? 1 : (j16 == jp1Var.getLong(0) ? 0 : -1)) == 0;
    }

    public final boolean c() {
        c2 c2Var = c2.f420104a;
        return ((Number) ((o32.g) ((oh5.n) c2.D).getValue()).p()).intValue() == 1 && d();
    }

    public final boolean d() {
        c2 c2Var = c2.f420104a;
        return (((Number) ((o32.g) ((oh5.n) c2.B).getValue()).p()).intValue() != 1 || oj.Q() || oj.a0()) ? false : true;
    }
}
