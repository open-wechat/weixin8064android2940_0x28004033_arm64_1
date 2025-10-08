package yd;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434799d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar) {
        super(0);
        this.f434799d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f434799d;
        e4 e4Var = (e4) ((oh5.n) nVar.f434816h).getValue();
        String str = nVar.f434810b;
        e4Var.d();
        try {
            m2.j("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", "[wxa_reload]onForeground appId[" + str + "] try restore top[" + nVar.f434811c + "] pages's rendering", null);
            Iterator itH0 = nVar.f434809a.h0(false);
            int i16 = 0;
            while (true) {
                com.tencent.mm.plugin.appbrand.page.e4 e4Var2 = (com.tencent.mm.plugin.appbrand.page.e4) itH0;
                if (!e4Var2.hasNext()) {
                    break;
                }
                u2 u2Var = (u2) e4Var2.next();
                i16++;
                if (i16 <= nVar.f434811c) {
                    kotlin.jvm.internal.o.d(u2Var);
                    nVar.c(u2Var);
                }
            }
        } catch (Throwable th6) {
            m2.n("Luggage.WXA.AppBrandPageViewMemoryRecycleStrategy", th6, "[wxa_reload]onForeground appId[" + str + ']', new Object[0]);
        }
        return f0.f319900a;
    }
}
