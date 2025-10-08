package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.ol2;
import wq4.pl2;

/* loaded from: classes2.dex */
public final class m extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String query, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(query, "query");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ol2 ol2Var = new ol2();
        ol2Var.set(3, query);
        ol2Var.set(2, gVar);
        ol2Var.set(1, i4.f235504a.b(6665, al2Var));
        ol2Var.set(4, np2.c.f(al2Var));
        lVar.f66574a = ol2Var;
        pl2 pl2Var = new pl2();
        pl2Var.set(0, new kd());
        kd kdVar = (kd) pl2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = pl2Var;
        lVar.f66577d = 6665;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersearchfans";
        k(lVar.a());
        m2.j("FinderFansSearchCGI", "FinderFansSearchCGI init query ".concat(query), null);
    }
}
