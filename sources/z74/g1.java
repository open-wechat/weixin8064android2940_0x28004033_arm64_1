package z74;

import b94.r2;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import vj.ja;
import vj.ka;

/* loaded from: classes9.dex */
public final class g1 extends r2 {

    /* renamed from: d */
    public int f442460d;

    /* renamed from: e */
    public final /* synthetic */ i1 f442461e;

    public g1(i1 i1Var) {
        this.f442461e = i1Var;
        ja jaVar = ka.f383150e;
        this.f442460d = 0;
    }

    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 state, ic0 event, jc0 jc0Var) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(event, "event");
        if (state.f241619d != this.f442460d) {
            i1 i1Var = this.f442461e;
            for (t tVar : i1Var.f442473f) {
                b0 b0Var = i1Var.f442471d;
                a84.c cVarO0 = b0Var != null ? b0Var.o0() : null;
                ja jaVar = ka.f383150e;
                tVar.A(cVarO0, jaVar.a(state.f241619d), jaVar.a(this.f442460d));
            }
            this.f442460d = state.f241619d;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e1(this.f442461e, hc0Var, jc0Var, state, event));
    }

    @Override // b94.r2, do5.o
    public void L0(do5.a aVar, do5.a aVar2) {
        this.f442461e.g0();
    }

    @Override // b94.r2, do5.o
    public void R0(hc0 hc0Var) {
        ((rd5.t0) rd5.t0.f344539d).B(new d1(this.f442461e, hc0Var));
    }

    @Override // b94.r2, b94.q2
    public void y0(hc0 hc0Var, int i16, int i17, jc0 jc0Var) {
        ((rd5.t0) rd5.t0.f344539d).B(new f1(this, hc0Var, i16, i17, jc0Var));
    }
}
