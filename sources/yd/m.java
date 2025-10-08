package yd;

import com.tencent.mm.plugin.appbrand.page.e4;
import com.tencent.mm.plugin.appbrand.page.u2;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(0);
        this.f434808d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f434808d;
        int i16 = 0;
        Iterator itH0 = nVar.f434809a.h0(false);
        while (true) {
            e4 e4Var = (e4) itH0;
            if (!e4Var.hasNext()) {
                return f0.f319900a;
            }
            u2 u2Var = (u2) e4Var.next();
            int i17 = i16 + 1;
            if (i16 >= nVar.f434811c) {
                kotlin.jvm.internal.o.d(u2Var);
                n.a(nVar, u2Var);
            }
            i16 = i17;
        }
    }
}
