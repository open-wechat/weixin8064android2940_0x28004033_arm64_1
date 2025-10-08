package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.fj2;
import wq4.gj2;
import wq4.hj2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class l0 extends d {

    /* renamed from: o */
    public final int f446429o;

    public l0(al2 al2Var, int i16, com.tencent.mm.protobuf.g gVar, long j16, float f16, float f17, int i17, int i18, int i19, fj2 fj2Var) {
        super(al2Var);
        this.f446429o = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        gj2 gj2Var = new gj2();
        i4 i4Var = i4.f235504a;
        gj2Var.set(1, i4Var.b(18132, al2Var));
        i4Var.h((rq0) gj2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(j16))), null);
        rq0 rq0Var = (rq0) gj2Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(i19));
        }
        gj2Var.set(2, Integer.valueOf(i16));
        gj2Var.set(3, gVar);
        gj2Var.set(4, Long.valueOf(j16));
        gj2Var.set(5, Float.valueOf(f16));
        gj2Var.set(6, Float.valueOf(f17));
        gj2Var.set(7, Integer.valueOf(i17));
        gj2Var.set(8, Integer.valueOf(i18));
        gj2Var.set(10, fj2Var);
        gj2Var.set(9, i4Var.m());
        lVar.f66574a = gj2Var;
        hj2 hj2Var = new hj2();
        hj2Var.set(0, new kd());
        kd kdVar = (kd) hj2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = hj2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpromotionstream";
        lVar.f66577d = 18132;
        StringBuilder sb6 = new StringBuilder("nativeDramaCgi_finderpromotionstream commentScene ");
        rq0 rq0Var2 = (rq0) gj2Var.getCustom(1);
        sb6.append(rq0Var2 != null ? Integer.valueOf(rq0Var2.getInteger(1)) : null);
        m2.j("Finder.FinderBaseCgi", sb6.toString(), null);
        k(lVar.a());
        m2.j("Finder.FinderBaseCgi", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
