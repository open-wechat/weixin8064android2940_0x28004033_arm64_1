package zo;

import com.tencent.mars.cdn.CdnLogic;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.qj2;
import wq4.rj2;

/* loaded from: classes2.dex */
public final class m0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(String username, int i16, long j16, long j17, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qj2 qj2Var = new qj2();
        qj2Var.set(1, username);
        qj2Var.set(3, Integer.valueOf(i16));
        qj2Var.set(4, Long.valueOf(j16));
        qj2Var.set(5, Long.valueOf(j17));
        qj2Var.set(2, i4.f235504a.a(CdnLogic.kAppTypeFestivalVideo));
        lVar.f66574a = qj2Var;
        rj2 rj2Var = new rj2();
        rj2Var.set(0, new kd());
        kd kdVar = (kd) rj2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = rj2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderqrcode";
        lVar.f66577d = CdnLogic.kAppTypeFestivalVideo;
        k(lVar.a());
    }
}
