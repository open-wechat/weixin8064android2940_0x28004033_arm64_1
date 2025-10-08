package z74;

import b94.q3;
import b94.r3;
import gf5.ic0;
import urgen.ur_0025.UR_8267;

/* loaded from: classes14.dex */
public final class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f442558d;

    /* renamed from: e */
    public final /* synthetic */ int f442559e;

    /* renamed from: f */
    public final /* synthetic */ ic0 f442560f;

    public x0(a1 a1Var, int i16, ic0 ic0Var) {
        this.f442558d = a1Var;
        this.f442559e = i16;
        this.f442560f = ic0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q3 q3Var = this.f442558d.f442408u;
        kotlin.jvm.internal.o.d(q3Var);
        UR_8267.UR_A155(((r3) q3Var).getCppPointer(), this.f442559e, this.f442560f.f240976d);
    }
}
