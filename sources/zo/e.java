package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.xq0;
import wq4.zq0;

/* loaded from: classes2.dex */
public final class e extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LinkedList objectIds, al2 al2Var, int i16, int i17) {
        rq0 rq0Var;
        super(al2Var);
        kotlin.jvm.internal.o.g(objectIds, "objectIds");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xq0 xq0Var = new xq0();
        xq0Var.set(2, objectIds);
        i4 i4Var = i4.f235504a;
        xq0Var.set(1, i4Var.b(8755, al2Var));
        xq0Var.set(3, Integer.valueOf(i16));
        xq0Var.set(4, i4Var.m());
        if (i17 != -1 && (rq0Var = (rq0) xq0Var.getCustom(1)) != null) {
            rq0Var.set(1, Integer.valueOf(i17));
        }
        lVar.f66574a = xq0Var;
        zq0 zq0Var = new zq0();
        zq0Var.set(0, new kd());
        kd kdVar = (kd) zq0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zq0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderbatchloadobject";
        lVar.f66577d = 8755;
        k(lVar.a());
        m2.j("FinderBatchLoadObjectCGI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
