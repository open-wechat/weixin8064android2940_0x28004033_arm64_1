package z71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import nb1.k;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f442303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f442304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f442305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f442306g;

    public g(p5 p5Var, j jVar, l lVar, int i16) {
        this.f442303d = p5Var;
        this.f442304e = jVar;
        this.f442305f = lVar;
        this.f442306g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p5 p5Var = this.f442303d;
        h7 h7VarL0 = null;
        if (!p5Var.isRunning() || p5Var.L == null) {
            m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "requestFullscreen, invalid state", null);
            return;
        }
        this.f442304e.getClass();
        m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "triggerAppFullScreenIfNeed", null);
        l lVar = this.f442305f;
        if (lVar instanceof h7) {
            h7VarL0 = (h7) lVar;
        } else if (lVar instanceof c0) {
            h7VarL0 = ((c0) lVar).l0();
        }
        if (h7VarL0 != null && h7VarL0.T1().t0()) {
            h7VarL0.T1().f79175w2.f85931g = true;
        }
        k fullscreenImpl = p5Var.L.getFullscreenImpl();
        View wrapperView = p5Var.L.getWrapperView();
        if (fullscreenImpl == null || wrapperView == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "requestFullscreen, state error, FullscreenImp[%s], fullscreenWebView[%s]", fullscreenImpl, wrapperView);
            return;
        }
        int i16 = this.f442306g;
        fullscreenImpl.e(wrapperView, i16);
        m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "requestFullscreen, target orientation:%s", Integer.valueOf(i16));
    }
}
