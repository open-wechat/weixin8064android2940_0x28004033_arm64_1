package y92;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import md2.k4;
import qb2.h4;
import tw4.u7;
import yc2.a4;
import zd2.d4;

/* loaded from: classes3.dex */
public class t2 {

    /* renamed from: a */
    public final String f433188a;

    /* renamed from: b */
    public final Context f433189b;

    /* renamed from: c */
    public final aj0.c f433190c;

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433191d;

    /* renamed from: e */
    public final di5.a f433192e;

    /* renamed from: f */
    public int f433193f;

    /* renamed from: g */
    public int f433194g;

    public t2(String TAG, Context context, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin, di5.a closeBlock) {
        kotlin.jvm.internal.o.g(TAG, "TAG");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        kotlin.jvm.internal.o.g(closeBlock, "closeBlock");
        this.f433188a = TAG;
        this.f433189b = context;
        this.f433190c = statusMonitor;
        this.f433191d = basePlugin;
        this.f433192e = closeBlock;
        this.f433194g = 1;
    }

    public void a(Bundle bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
    }

    public final void b() {
        k4 k4Var = k4.f304092a;
        Context context = this.f433189b;
        tb2.e eVarS0 = this.f433191d.S0();
        Context context2 = this.f433189b;
        String string = context2.getString(R.string.ec6);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context2.getString(R.string.ec4);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        if (k4Var.D(context, eVarS0, string, string2, new s2(this))) {
            this.f433192e.invoke();
        } else {
            c();
        }
    }

    public final void c() {
        String str = this.f433188a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "SHEET_MORE_ACTION_AUDIO_LINK", null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f433191d;
        boolean z16 = false;
        if (!((d4) iVar.P0(d4.class)).U3()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "skip apply mic, disable mic", null);
            Context context = this.f433189b;
            u7.makeText(context, context.getResources().getString(R.string.dn2), 0).show();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_TYPE", 1);
        bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", this.f433193f);
        bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", this.f433194g);
        a(bundle);
        aj0.b bVar = aj0.b.f3806r3;
        aj0.c cVar = this.f433190c;
        cVar.statusChange(bVar, bundle);
        this.f433192e.invoke();
        if (cVar.getLiveRole() == 0) {
            if (this.f433194g != 2) {
                h4 h4Var = ((d4) iVar.S0().a(d4.class)).Y;
                if (h4Var != null && h4Var.k()) {
                    z16 = true;
                }
                if (!z16) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0.Xd((yc2.p0) mVarC, a4.f433738g, null, 0, 6, null);
                    return;
                } else {
                    a4 a4Var = a4.f433735J;
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 33", null);
                    bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.p0.Xd((yc2.p0) mVarC2, a4Var, null, 0, 6, null);
                    return;
                }
            }
            h4 h4Var2 = ((d4) iVar.S0().a(d4.class)).Y;
            if (h4Var2 != null && h4Var2.k()) {
                z16 = true;
            }
            if (z16) {
                a4 a4Var2 = a4.L;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 35", null);
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.Xd((yc2.p0) mVarC3, a4Var2, null, 0, 6, null);
                return;
            }
            a4 a4Var3 = a4.A;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 24", null);
            bv4.m mVarC4 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            yc2.p0.Xd((yc2.p0) mVarC4, a4Var3, null, 0, 6, null);
        }
    }
}
