package yd;

import com.tencent.mm.plugin.appbrand.page.e4;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class i implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434803d;

    public i(n nVar) {
        this.f434803d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        n nVar = this.f434803d;
        try {
            m2.j("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", "[wxa_reload]onBackground appId[" + nVar.f434810b + "] try pause all pages's rendering, delay[" + ((Number) ((oh5.n) nVar.f434815g).getValue()).longValue() + "] switch[" + nVar.f434813e + ']', null);
            if (nVar.f434813e) {
                Iterator itH0 = nVar.f434809a.h0(false);
                int i16 = 0;
                while (true) {
                    e4 e4Var = (e4) itH0;
                    if (!e4Var.hasNext()) {
                        break;
                    }
                    u2 u2Var = (u2) e4Var.next();
                    i16++;
                    if (i16 > nVar.f434814f) {
                        kotlin.jvm.internal.o.d(u2Var);
                        n.a(nVar, u2Var);
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th6, "[wxa_reload]onBackground appId[" + nVar.f434810b + ']', new Object[0]);
        }
        return false;
    }
}
