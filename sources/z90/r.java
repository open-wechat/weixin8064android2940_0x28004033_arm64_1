package z90;

import aa0.t;
import aa0.u;
import aa0.x;
import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;
import pk0.f0;
import pk0.j0;

@cv4.b
/* loaded from: classes3.dex */
public final class r extends w implements x, t {
    public f0 aa(Object target, Context context, u extData) {
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(extData, "extData");
        o34.m mVar = o34.m.f316349a;
        String strA = extData.a();
        o34.p pVar = o34.m.f316350b;
        if (pVar != null) {
            return j0.H(pVar, target, context, "wxe208ce76dfa39515", "frames", strA, false, 32, null);
        }
        return null;
    }

    public void da(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        m2.j("MicroMsg.MagicLiveCardOuterService", "register appId:".concat(appId), null);
        o34.m mVar = o34.m.f316349a;
        synchronized (mVar) {
            if (!mVar.c()) {
                m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "register not open!", null);
                return;
            }
            ((q3) ((oh5.n) o34.m.f316351c).getValue()).removeCallbacks(new o34.l(o34.m.f316353e));
            if (o34.m.f316350b != null) {
                m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "has registered", null);
                o34.p pVar = o34.m.f316350b;
                if (pVar != null) {
                    pVar.i0();
                }
                return;
            }
            o34.p pVar2 = new o34.p();
            pVar2.P();
            o34.k kVar = new o34.k();
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardService", "register AppId:".concat(appId), null);
            pVar2.D = kVar;
            pVar2.i0();
            o34.m.f316350b = pVar2;
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "register AppId:".concat(appId), null);
        }
    }

    public void fa(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        o34.m mVar = o34.m.f316349a;
        o34.p pVar = o34.m.f316350b;
        if (pVar != null) {
            pVar.c0(id6);
        }
    }

    public void ga(aa0.w wVar) {
        if (!o34.m.f316349a.c()) {
            m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "setFinderLiveCallback not open!", null);
            return;
        }
        o34.p pVar = o34.m.f316350b;
        if (pVar != null) {
            Objects.toString(wVar);
            aa0.w wVar2 = pVar.B;
            if (wVar2 != null) {
                wVar2.hashCode();
            }
            if (wVar != null) {
                wVar.hashCode();
            }
            pVar.B = wVar;
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        o34.m.f316349a.b();
    }
}
