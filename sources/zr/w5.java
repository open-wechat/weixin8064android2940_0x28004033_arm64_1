package zr;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Set;
import nt0.ac;

/* loaded from: classes8.dex */
public class w5 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        boolean z16;
        if (rg0.j1.a()) {
            com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.plugin.appbrand.appusage.k2 k2Var = com.tencent.mm.plugin.appbrand.appusage.k2.f72091a;
            String strG = yy0.j1.g(p0Var.f66635a.f395287h);
            if (x8.K0(strG)) {
                return;
            }
            Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
            zc1.k0.a().postToWorker(new com.tencent.mm.plugin.appbrand.appusage.j2(k2Var, strG));
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
        if (rg0.j1.a()) {
            com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
        }
    }
}
