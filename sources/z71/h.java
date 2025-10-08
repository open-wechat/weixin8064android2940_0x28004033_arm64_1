package z71;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import nb1.k;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f442307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f442308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f442309f;

    public h(p5 p5Var, j jVar, l lVar) {
        this.f442307d = p5Var;
        this.f442308e = jVar;
        this.f442309f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        p5 p5Var = this.f442307d;
        if (!p5Var.isRunning() || (zaVar = p5Var.L) == null) {
            m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "exitFullscreen, invalid state", null);
            return;
        }
        k fullscreenImpl = zaVar.getFullscreenImpl();
        if (fullscreenImpl == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "exitFullscreen, state error", null);
            return;
        }
        this.f442308e.getClass();
        m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "triggerAppHalfScreenIfNeed", null);
        l lVar = this.f442309f;
        h7 h7VarL0 = lVar instanceof h7 ? (h7) lVar : lVar instanceof c0 ? ((c0) lVar).l0() : null;
        if (h7VarL0 != null && h7VarL0.T1().t0() && !h7VarL0.T1().a0().D1.P) {
            h7VarL0.T1().f79175w2.f85931g = false;
        }
        fullscreenImpl.g();
        m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "exitFullscreen", null);
    }
}
