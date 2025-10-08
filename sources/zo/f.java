package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.lz0;
import wq4.mz0;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class f extends d {
    public f(com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lz0 lz0Var = new lz0();
        lz0Var.set(1, gVar);
        lz0Var.set(2, i4.f235504a.b(5905, al2Var));
        lVar.f66574a = lz0Var;
        mz0 mz0Var = new mz0();
        mz0Var.set(0, new kd());
        kd kdVar = (kd) mz0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = mz0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetblockposterlist";
        lVar.f66577d = 5905;
        k(lVar.a());
        m2.j("FinderBlockPosterListCGI", "FinderBlockPosterListCGI init", null);
    }
}
