package yd;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.w6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class a extends com.tencent.luggage.sdk.jsapi.component.a implements w6 {
    public a(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        super(bVar);
    }

    public void D(nb1.g gVar) {
    }

    public final String H() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarF = F();
        if (lVarF != null) {
            return lVarF.getAppId();
        }
        m2.n("Luggage.AbstractPageViewRenderer", new Throwable(), "getAppId", new Object[0]);
        return null;
    }

    public Context I() {
        Context f139119d = ((com.tencent.luggage.sdk.jsapi.component.b) F()).getF139119d();
        return f139119d == null ? a3.f181960a : f139119d;
    }

    public ge.n J() {
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) F();
        if (bVar == null) {
            return null;
        }
        return bVar.T1();
    }

    public boolean b() {
        return false;
    }

    public void l() {
        for (Object obj : E()) {
            if (obj instanceof db1.c) {
                ((db1.c) obj).c();
            }
        }
    }

    public void n() {
        for (Object obj : E()) {
            if (obj instanceof db1.c) {
                ((db1.c) obj).onDestroy();
            }
        }
        synchronized (this.f28861e) {
            ((HashMap) this.f28861e).clear();
        }
        synchronized (this) {
            this.f28860d = null;
        }
    }

    public void o() {
        for (Object obj : E()) {
            if (obj instanceof db1.c) {
                ((db1.c) obj).b();
            }
        }
    }

    public void w(Map map, qd qdVar) {
    }

    public void x() {
    }
}
