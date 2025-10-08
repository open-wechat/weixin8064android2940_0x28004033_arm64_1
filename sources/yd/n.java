package yd;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.page.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final g3 f434809a;

    /* renamed from: b, reason: collision with root package name */
    public final String f434810b;

    /* renamed from: c, reason: collision with root package name */
    public int f434811c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f434812d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f434813e;

    /* renamed from: f, reason: collision with root package name */
    public final int f434814f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f434815g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f434816h;

    public n(g3 pageContainer) {
        kotlin.jvm.internal.o.g(pageContainer, "pageContainer");
        this.f434809a = pageContainer;
        AppBrandRuntime runtime = pageContainer.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        g gVar = new g(this);
        String str = runtime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        gVar.invoke(kVar);
        runtime.M.a(kVar);
        this.f434810b = pageContainer.getAppId();
        this.f434811c = 2;
        this.f434812d = true;
        this.f434813e = true;
        this.f434814f = 1;
        this.f434815g = oh5.h.a(new h(this));
        this.f434816h = oh5.h.a(new j(this));
    }

    public static final void a(n nVar, u2 u2Var) {
        db1.f fVar;
        db1.f fVar2;
        nVar.getClass();
        if (!(u2Var instanceof x1)) {
            p5 currentPageView = u2Var.getCurrentPageView();
            if (currentPageView == null || (fVar = (db1.f) currentPageView.P0(db1.f.class)) == null) {
                return;
            }
            fVar.b0();
            return;
        }
        x1 x1Var = (x1) u2Var;
        x1Var.getClass();
        for (p5 p5Var : ((HashMap) x1Var.f82135q1).values()) {
            if (p5Var != null && (fVar2 = (db1.f) p5Var.P0(db1.f.class)) != null) {
                fVar2.b0();
            }
        }
    }

    public static final void b(n nVar, qd qdVar) {
        zd.a aVar;
        String str = nVar.f434810b;
        try {
            g3 g3Var = nVar.f434809a;
            u2 u2VarT = g3Var.t(g3Var.getCurrentPage());
            if (u2VarT == null || (aVar = (zd.a) u2VarT.getCurrentPageView().P0(zd.a.class)) == null) {
                return;
            }
            m2.j("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", "[wxa_reload]tryReloadNearestInvisiblePage appId[" + str + "] reload[" + aVar.m() + "] type[" + qdVar + ']', null);
        } catch (Throwable th6) {
            m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th6, "[wxa_reload]tryReloadNearestInvisiblePage appId[" + str + "] type[" + qdVar + ']', new Object[0]);
        }
    }

    public final void c(u2 u2Var) {
        db1.f fVar;
        db1.f fVar2;
        if (!(u2Var instanceof x1)) {
            p5 currentPageView = u2Var.getCurrentPageView();
            if (currentPageView == null || (fVar = (db1.f) currentPageView.P0(db1.f.class)) == null) {
                return;
            }
            fVar.V();
            return;
        }
        x1 x1Var = (x1) u2Var;
        x1Var.getClass();
        for (p5 p5Var : ((HashMap) x1Var.f82135q1).values()) {
            if (p5Var != null && (fVar2 = (db1.f) p5Var.P0(db1.f.class)) != null) {
                fVar2.V();
            }
        }
    }

    public final void d(qd qdVar) {
        try {
            g3 g3Var = this.f434809a;
            u2 u2VarT = g3Var.t(g3Var.getCurrentPage());
            if (u2VarT != null) {
                c(u2VarT);
            }
        } catch (Throwable th6) {
            m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th6, "[wxa_reload]tryRestoreRenderingOfNearestInvisiblePage appId[" + this.f434810b + "] type[" + qdVar + ']', new Object[0]);
        }
    }
}
