package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import j61.n1;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.tk2;
import wq4.uk2;

/* loaded from: classes2.dex */
public final class n0 extends d {
    public n0(al2 al2Var) {
        super(al2Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        tk2 tk2Var = new tk2();
        i4 i4Var = i4.f235504a;
        tk2Var.set(1, i4Var.b(n1.CTRL_INDEX, al2Var));
        tk2Var.set(2, i4Var.m());
        lVar.f66574a = tk2Var;
        uk2 uk2Var = new uk2();
        uk2Var.set(0, new kd());
        kd kdVar = (kd) uk2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = uk2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderrefreshpreloadinfo";
        lVar.f66577d = n1.CTRL_INDEX;
        k(lVar.a());
        m2.j("FinderRefreshPreloadInfoCGI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
