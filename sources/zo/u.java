package zo;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.List;
import wq4.d01;
import wq4.e01;

/* loaded from: classes2.dex */
public final class u extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String finderUsername, List list) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        d01 d01Var = new d01();
        d01Var.set(2, finderUsername);
        if (list != null) {
            d01Var.getList(3).addAll(list);
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.F7).getValue()).p()).intValue() == 1) {
            d01Var.set(4, Integer.valueOf(d01Var.getInteger(4) | 1));
        }
        if (((Number) ((o32.g) ((oh5.n) a20.G7).getValue()).p()).intValue() == 1) {
            d01Var.set(4, Integer.valueOf(d01Var.getInteger(4) | 2));
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 21564;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetdiagnosisdata";
        lVar.f66574a = d01Var;
        lVar.f66575b = new e01();
        k(lVar.a());
    }
}
