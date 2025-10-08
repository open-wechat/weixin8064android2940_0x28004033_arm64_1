package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.jz0;
import wq4.kd;
import wq4.kz0;
import wq4.oh5;

/* loaded from: classes.dex */
public final class s extends d {
    public s(com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        jz0 jz0Var = new jz0();
        jz0Var.set(1, np2.c.f(al2Var));
        jz0Var.set(2, gVar);
        jz0Var.set(3, i4.f235504a.b(3717, al2Var));
        lVar.f66574a = jz0Var;
        kz0 kz0Var = new kz0();
        kz0Var.set(0, new kd());
        kd kdVar = (kd) kz0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = kz0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetblacklist";
        lVar.f66577d = 3717;
        k(lVar.a());
        m2.j("FinderGetBlackListCGI", "FinderGetBlackListCGI init", null);
    }
}
