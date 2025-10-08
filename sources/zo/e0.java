package zo;

import wq4.g51;
import wq4.h51;

/* loaded from: classes2.dex */
public final class e0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(String finderUsername, int i16) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        g51 g51Var = new g51();
        g51Var.set(2, finderUsername);
        g51Var.set(3, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 17829;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetusermoreinfo";
        lVar.f66574a = g51Var;
        lVar.f66575b = new h51();
        k(lVar.a());
    }
}
