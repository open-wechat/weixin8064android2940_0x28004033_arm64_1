package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import wq4.al2;
import wq4.cd2;
import wq4.gs2;
import wq4.hs2;
import wq4.is2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class t0 extends d {
    public t0(al2 al2Var, int i16, long j16, long j17, int i17, long j18) {
        LinkedList list;
        cd2 cd2Var;
        String string;
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        hs2 hs2Var = new hs2();
        i4 i4Var = i4.f235504a;
        hs2Var.set(1, i4Var.b(16497, al2Var));
        hs2Var.set(2, Integer.valueOf(i16));
        hs2Var.set(3, Long.valueOf(j16));
        hs2Var.set(4, Long.valueOf(j17));
        gs2 gs2Var = new gs2();
        gs2Var.set(0, Integer.valueOf(i17));
        gs2Var.set(1, Long.valueOf(j18));
        hs2Var.set(5, gs2Var);
        i4Var.h((rq0) hs2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j18))), null);
        lVar.f66574a = hs2Var;
        is2 is2Var = new is2();
        is2Var.set(0, new kd());
        kd kdVar = (kd) is2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = is2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderunlocknativedrama";
        lVar.f66577d = 16497;
        StringBuilder sb6 = new StringBuilder("nativeDramaCgi_finderunlocknativedrama commentScene ");
        rq0 rq0Var = (rq0) hs2Var.getCustom(1);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(1)) : null);
        sb6.append(" sessionBuff length ");
        rq0 rq0Var2 = (rq0) hs2Var.getCustom(1);
        sb6.append((rq0Var2 == null || (list = rq0Var2.getList(7)) == null || (cd2Var = (cd2) ph5.n0.X(list)) == null || (string = cd2Var.getString(1)) == null) ? null : Integer.valueOf(string.length()));
        m2.j("Finder.FinderBaseCgi", sb6.toString(), null);
        k(lVar.a());
    }
}
