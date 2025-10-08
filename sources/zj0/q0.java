package zj0;

import com.tencent.mm.sdk.platformtools.m2;
import js0.k8;
import ls0.g5;
import ls0.p4;

/* loaded from: classes6.dex */
public interface q0 extends bv4.m {
    static void V6(q0 q0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: releaseSdk");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        ((k8) q0Var).getClass();
        m2.j("MicroMsg.MaasManagerFeatureServiceImpl", "releaseSdk() called", null);
        g5 g5Var = g5.f299614a;
        m2.j("MicroMsg.MaasManager", "release - start release", null);
        kotlinx.coroutines.l.d(g5Var.r(), null, null, new p4(true, z16, null), 3, null);
    }
}
