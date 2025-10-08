package z74;

import f74.d3;
import vj.e9;

/* loaded from: classes9.dex */
public final class j1 implements e9 {
    @Override // vj.e9
    public d3 T(boolean z16, g74.a tingBizType) {
        b0 b0VarA;
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        a aVar = b.f442414b;
        synchronized (aVar) {
            b0VarA = aVar.a(tingBizType, null);
        }
        if (z16) {
            o74.r.f317237d.r0().d(b0VarA);
        }
        return b0VarA;
    }

    @Override // vj.e9
    public void a0(d3 player) {
        kotlin.jvm.internal.o.g(player, "player");
        o74.r.f317237d.r0().d(player);
    }

    @Override // vj.e9
    public d3 o() {
        return o74.r.f317237d.r0().f442539c;
    }
}
